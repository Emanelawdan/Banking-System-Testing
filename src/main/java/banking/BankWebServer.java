package banking;

import bank.CreditScoreCheck;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalTime;
import java.util.*;

/**
 * Small web server for the GUI.
 * It shows the HTML pages and passes every button click to the team's banking classes.
 * Run main(), then open http://localhost:8080/login.html
 */
public class BankWebServer {

    private static final String ADMIN_ID = "ACC-9999";

    // The team's classes
    private static AccountService accountService;
    private static ClientController controller;
    private static CreditCheckedTransferService transferService;
    private static final CreditScoreCheck creditScoreCheck = new CreditScoreCheck();

    // Extra information that the Account class does not store (key = account number)
    private static final List<String> accountNumbers = new ArrayList<>();
    private static final Map<String, String> names = new HashMap<>();
    private static final Map<String, String> passwords = new HashMap<>();
    private static final Map<String, Integer> creditScores = new HashMap<>();

    // Who is logged in (key = random token, value = Client ID)
    private static final Map<String, String> sessions = new HashMap<>();

    private static final List<String> auditLog = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        loadDemoData();
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 8090), 0);
        server.createContext("/", BankWebServer::handleRequest);
        server.start();
        System.out.println("Bank GUI is running: http://localhost:8090/login.html");
    }

    // ---------- Test data ----------

    private static void loadDemoData() {
        accountService = new AccountService();
        controller = new ClientController(accountService);
        transferService = new CreditCheckedTransferService(accountService);
        accountNumbers.clear();
        auditLog.clear();

        addClient("ACC-1001", "Ali Hassan",  "pass1001", 5000, "Verified",   750);
        addClient("ACC-1002", "Sara Adel",   "pass1002", 2000, "Verified",   500);
        addClient("ACC-1003", "Omar Khaled", "pass1003", 3000, "Suspended",  700);
        addClient("ACC-1004", "Mona Samir",  "pass1004", 1000, "Closed",     700);
        addClient("ACC-1005", "Youssef Ali", "pass1005", 1500, "Unverified", 700);
        addClient("ACC-1006", "Laila Nabil", "pass1006", 4000, "Verified",   299); // invalid score

        passwords.put(ADMIN_ID, "admin123");
    }

    private static void addClient(String number, String name, String password,
                                  double balance, String status, int creditScore) {
        accountService.addAccount(new Account(number, balance, status));
        accountNumbers.add(number);
        names.put(number, name);
        passwords.put(number, password);
        creditScores.put(number, creditScore);
    }

    // ---------- Receiving requests from the browser ----------

    private static void handleRequest(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();

        // GET = the browser wants a page, POST = the user pressed a button
        if (exchange.getRequestMethod().equals("GET")) {
            sendPage(exchange, path);
            return;
        }

        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        String answer = handleAction(path, readFields(body));
        send(exchange, 200, "text/plain", answer.getBytes(StandardCharsets.UTF_8));
    }

    private static String handleAction(String path, Map<String, String> fields) {
        if (path.equals("/login")) {
            return login(fields);
        }
        if (path.equals("/reset")) {
            loadDemoData();
            return "Demo data was reset";
        }

        // Everything below needs a logged-in user
        String userId = sessions.get(fields.get("token"));
        if (userId == null) {
            return "NOT_LOGGED_IN";
        }
        if (path.equals("/logout")) {
            sessions.remove(fields.get("token"));
            return "OK";
        }

        if (userId.equals(ADMIN_ID)) {
            switch (path) {
                case "/accounts": return listAccounts();
                case "/log":      return String.join("\n", auditLog);
                case "/action":   return adminAction(fields.get("account"), fields.get("trigger"));
                default:          return "NOT_ALLOWED";
            }
        }

        switch (path) {
            case "/account":  return accountSummary(userId);
            case "/deposit":  return deposit(userId, readAmount(fields));
            case "/withdraw": return withdraw(userId, readAmount(fields));
            case "/transfer": return transfer(userId, fields.get("target"), readAmount(fields));
            default:          return "NOT_ALLOWED";
        }
    }

    // ---------- Login ----------

    private static String login(Map<String, String> fields) {
        String id = fields.getOrDefault("clientId", "");
        String password = fields.getOrDefault("password", "");
        String role = fields.getOrDefault("role", "");

        if (!password.equals(passwords.get(id))) {
            return "Login failed: Wrong Client ID or password.";
        }
        String realRole = id.equals(ADMIN_ID) ? "Administrator" : "Client";
        if (!realRole.equals(role)) {
            return "Login failed: This user is not registered as " + role + ".";
        }
        String token = UUID.randomUUID().toString();
        sessions.put(token, id);
        return "OK|" + token;
    }

    // ---------- Client actions ----------

    private static String accountSummary(String id) {
        Account account = accountService.findAccount(id);
        return names.get(id) + "|" + id + "|" + money(account.getBalance()) + "|" + account.getStatus();
    }

    private static String deposit(String id, double amount) {
        // Account.deposit() accepts Suspended and Unverified accounts, so the GUI checks first
        if (!isVerified(id)) {
            return "Deposit failed: Account is not Verified";
        }
        if (amount <= 0) {
            return "Deposit failed: Invalid amount";
        }
        String message = controller.handleDeposit(id, amount);
        log(id + " deposit $" + money(amount) + " - " + message);
        return message;
    }

    private static String withdraw(String id, double amount) {
        // Account.withdraw() accepts Unverified accounts, so the GUI checks first
        if (!isVerified(id)) {
            return "Withdrawal failed: Account is not Verified";
        }
        if (amount <= 0) {
            return "Withdrawal failed: Invalid amount";
        }
        String message;
        try {
            if (creditScoreCheck.isApproved(creditScores.get(id), amount, "Verified")) {
                message = controller.handleWithdrawal(id, amount);
            } else {
                message = "Transaction denied: Credit score below 600 threshold for high-value requests.";
            }
        } catch (IllegalArgumentException e) {
            message = e.getMessage();
        }
        log(id + " withdraw $" + money(amount) + " - " + message);
        return message;
    }

    private static String transfer(String id, String targetId, double amount) {
        if (id.equals(targetId)) {
            return "Transfer failed: Cannot transfer to the same account";
        }
        // Account.transfer() accepts Suspended and Unverified targets, so the GUI checks first
        if (accountService.findAccount(targetId) != null && !isVerified(targetId)) {
            return "Transfer failed: Target account is not Verified";
        }
        String message;
        try {
            message = transferService.transfer(id, targetId, amount, creditScores.get(id));
        } catch (IllegalArgumentException e) {
            message = e.getMessage();
        }
        log(id + " transfer $" + money(amount) + " to " + targetId + " - " + message);
        return message;
    }

    // ---------- Admin actions ----------

    private static String listAccounts() {
        List<String> lines = new ArrayList<>();
        for (String number : accountNumbers) {
            String status = accountService.findAccount(number).getStatus();
            lines.add(number + "|" + names.get(number) + "|" + status);
        }
        return String.join("\n", lines);
    }

    private static String adminAction(String number, String trigger) {
        Account account = accountService.findAccount(number);
        if (account == null || trigger == null) {
            return "Action blocked: Account not found";
        }
        String before = account.getStatus();
        account.updateStatus(trigger); // the team's state machine decides
        String after = account.getStatus();

        String message;
        if (before.equals(after)) {
            message = "Action blocked: " + trigger + " is not allowed for " + before + " account " + number;
        } else {
            message = number + " changed from " + before + " to " + after;
        }
        log(message);
        return message;
    }

    // ---------- Small helpers ----------

    private static boolean isVerified(String id) {
        return accountService.findAccount(id).getStatus().equals("Verified");
    }

    /** Returns 0 (always rejected) when the text is not a normal number. */
    private static double readAmount(Map<String, String> fields) {
        try {
            double amount = Double.parseDouble(fields.getOrDefault("amount", ""));
            return Double.isFinite(amount) ? amount : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static String money(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private static void log(String text) {
        auditLog.add(LocalTime.now().withNano(0) + "  " + text);
    }

    /** Turns "amount=50&target=ACC-1002" into a map. */
    private static Map<String, String> readFields(String body) {
        Map<String, String> fields = new HashMap<>();
        for (String pair : body.split("&")) {
            String[] parts = pair.split("=", 2);
            if (parts.length == 2) {
                fields.put(parts[0], URLDecoder.decode(parts[1], StandardCharsets.UTF_8));
            }
        }
        return fields;
    }

    private static void sendPage(HttpExchange exchange, String path) throws IOException {
        if (path.equals("/")) {
            path = "/login.html";
        }
        List<String> pages = List.of("/login.html", "/dashboard.html", "/admin.html", "/style.css");
        if (!pages.contains(path)) {
            send(exchange, 404, "text/plain", "Page not found".getBytes(StandardCharsets.UTF_8));
            return;
        }
        String type = path.endsWith(".css") ? "text/css" : "text/html";
        try (InputStream file = BankWebServer.class.getResourceAsStream("/web" + path)) {
            if (file == null) {
                String text = "Missing file: src/main/resources/web" + path;
                send(exchange, 404, "text/plain", text.getBytes(StandardCharsets.UTF_8));
                return;
            }
            send(exchange, 200, type, file.readAllBytes());
        }
    }

    private static void send(HttpExchange exchange, int code, String type, byte[] data) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", type + "; charset=utf-8");
        exchange.sendResponseHeaders(code, data.length == 0 ? -1 : data.length);
        if (data.length > 0) {
            exchange.getResponseBody().write(data);
        }
        exchange.close();
    }
}
