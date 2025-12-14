import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

public class ISPAutomationSystem {

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", new MyHandler());
        server.setExecutor(null); // creates a default executor
        server.start();
        System.out.println("Server started at http://localhost:8080");
    }

    static class MyHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange t) throws IOException {
            String response = getHTML();
            t.sendResponseHeaders(200, response.length());
            OutputStream os = t.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }

    private static String getHTML() {
        return "<!DOCTYPE html>\n" +
            "<html lang=\"en\">\n" +
            "<head>\n" +
            "    <meta charset=\"UTF-8\">\n" +
            "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
            "    <title>Internet Service Provider Automation System</title>\n" +
            "    <style>\n" +
            "        body {\n" +
            "            font-family: Arial, sans-serif;\n" +
            "            margin: 0;\n" +
            "            padding: 0;\n" +
            "            background-color: #f4f4f4;\n" +
            "            color: #333;\n" +
            "        }\n" +
            "        header {\n" +
            "            background-color: #007bff;\n" +
            "            color: white;\n" +
            "            padding: 20px;\n" +
            "            text-align: center;\n" +
            "        }\n" +
            "        nav {\n" +
            "            background-color: #333;\n" +
            "            overflow: hidden;\n" +
            "        }\n" +
            "        nav a {\n" +
            "            float: left;\n" +
            "            display: block;\n" +
            "            color: white;\n" +
            "            text-align: center;\n" +
            "            padding: 14px 16px;\n" +
            "            text-decoration: none;\n" +
            "        }\n" +
            "        nav a:hover {\n" +
            "            background-color: #ddd;\n" +
            "            color: black;\n" +
            "        }\n" +
            "        .container {\n" +
            "            padding: 20px;\n" +
            "            max-width: 1200px;\n" +
            "            margin: 0 auto;\n" +
            "        }\n" +
            "        .section {\n" +
            "            background-color: white;\n" +
            "            margin: 20px 0;\n" +
            "            padding: 20px;\n" +
            "            border-radius: 8px;\n" +
            "            box-shadow: 0 0 10px rgba(0,0,0,0.1);\n" +
            "        }\n" +
            "        form {\n" +
            "            display: flex;\n" +
            "            flex-direction: column;\n" +
            "        }\n" +
            "        label {\n" +
            "            margin-top: 10px;\n" +
            "        }\n" +
            "        input, button, select, textarea {\n" +
            "            padding: 10px;\n" +
            "            margin-top: 5px;\n" +
            "            border: 1px solid #ccc;\n" +
            "            border-radius: 4px;\n" +
            "        }\n" +
            "        button {\n" +
            "            background-color: #007bff;\n" +
            "            color: white;\n" +
            "            cursor: pointer;\n" +
            "        }\n" +
            "        button:hover {\n" +
            "            background-color: #0056b3;\n" +
            "        }\n" +
            "        #output {\n" +
            "            margin-top: 20px;\n" +
            "            padding: 10px;\n" +
            "            background-color: #e9ecef;\n" +
            "            border-radius: 4px;\n" +
            "        }\n" +
            "    </style>\n" +
            "</head>\n" +
            "<body>\n" +
            "    <header>\n" +
            "        <h1>Internet Service Provider Automation System</h1>\n" +
            "        <p>Manage your ISP services efficiently</p>\n" +
            "    </header>\n" +
            "    <nav>\n" +
            "        <a href=\"#dashboard\">Dashboard</a>\n" +
            "        <a href=\"#customers\">Customers</a>\n" +
            "        <a href=\"#billing\">Billing</a>\n" +
            "        <a href=\"#support\">Support</a>\n" +
            "    </nav>\n" +
            "    <div class=\"container\">\n" +
            "        <div id=\"dashboard\" class=\"section\">\n" +
            "            <h2>Dashboard</h2>\n" +
            "            <p>Welcome to the ISP Automation System. Use the forms below to simulate operations.</p>\n" +
            "        </div>\n" +
            "        <div id=\"customers\" class=\"section\">\n" +
            "            <h2>Customer Management</h2>\n" +
            "            <form id=\"customerForm\">\n" +
            "                <label for=\"customerName\">Customer Name:</label>\n" +
            "                <input type=\"text\" id=\"customerName\" required>\n" +
            "                <label for=\"customerEmail\">Email:</label>\n" +
            "                <input type=\"email\" id=\"customerEmail\" required>\n" +
            "                <label for=\"plan\">Plan:</label>\n" +
            "                <select id=\"plan\">\n" +
            "                    <option value=\"Basic\">Basic (10 Mbps)</option>\n" +
            "                    <option value=\"Standard\">Standard (50 Mbps)</option>\n" +
            "                    <option value=\"Premium\">Premium (100 Mbps)</option>\n" +
            "                </select>\n" +
            "                <button type=\"submit\">Add Customer</button>\n" +
            "            </form>\n" +
            "            <div id=\"customerOutput\"></div>\n" +
            "        </div>\n" +
            "        <div id=\"billing\" class=\"section\">\n" +
            "            <h2>Billing</h2>\n" +
            "            <form id=\"billingForm\">\n" +
            "                <label for=\"customerId\">Customer ID:</label>\n" +
            "                <input type=\"text\" id=\"customerId\" required>\n" +
            "                <label for=\"amount\">Amount:</label>\n" +
            "                <input type=\"number\" id=\"amount\" required>\n" +
            "                <button type=\"submit\">Generate Bill</button>\n" +
            "            </form>\n" +
            "            <div id=\"billingOutput\"></div>\n" +
            "        </div>\n" +
            "        <div id=\"support\" class=\"section\">\n" +
            "            <h2>Support</h2>\n" +
            "            <form id=\"supportForm\">\n" +
            "                <label for=\"issue\">Describe Issue:</label>\n" +
            "                <textarea id=\"issue\" rows=\"4\" required></textarea>\n" +
            "                <button type=\"submit\">Submit Ticket</button>\n" +
            "            </form>\n" +
            "            <div id=\"supportOutput\"></div>\n" +
            "        </div>\n" +
            "    </div>\n" +
            "    <script>\n" +
            "        // Simple JavaScript to simulate functionality (no backend, just client-side demo)\n" +
            "        document.getElementById('customerForm').addEventListener('submit', function(e) {\n" +
            "            e.preventDefault();\n" +
            "            const name = document.getElementById('customerName').value;\n" +
            "            const email = document.getElementById('customerEmail').value;\n" +
            "            const plan = document.getElementById('plan').value;\n" +
            "            document.getElementById('customerOutput').innerHTML = `<p>Customer added: ${name} (${email}) - Plan: ${plan}</p>`;\n" +
            "        });\n" +
            "\n" +
            "        document.getElementById('billingForm').addEventListener('submit', function(e) {\n" +
            "            e.preventDefault();\n" +
            "            const id = document.getElementById('customerId').value;\n" +
            "            const amount = document.getElementById('amount').value;\n" +
            "            document.getElementById('billingOutput').innerHTML = `<p>Bill generated for Customer ID ${id}: $${amount}</p>`;\n" +
            "        });\n" +
            "\n" +
            "        document.getElementById('supportForm').addEventListener('submit', function(e) {\n" +
            "            e.preventDefault();\n" +
            "            const issue = document.getElementById('issue').value;\n" +
            "            document.getElementById('supportOutput').innerHTML = `<p>Support ticket submitted: ${issue}</p>`;\n" +
            "        });\n" +
            "    </script>\n" +
            "</body>\n" +
            "</html>";
    }
}