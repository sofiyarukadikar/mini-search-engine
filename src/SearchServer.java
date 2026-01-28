import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.util.*;

public class SearchServer {

    static HashMap<String, List<String>> index = new HashMap<>();

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

        server.createContext("/upload", new UploadHandler());
        server.createContext("/search", new SearchHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("Server running on http://localhost:8000");
    }

    static void addCORS(HttpExchange exchange) {
        Headers headers = exchange.getResponseHeaders();
        headers.add("Access-Control-Allow-Origin", "*");
        headers.add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        headers.add("Access-Control-Allow-Headers", "Content-Type, X-Filename");
    }

    static class UploadHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {

            addCORS(exchange);

            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (!"POST".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(405, -1);
                return;
            }
            Headers headers = exchange.getRequestHeaders();
            String filename = headers.getFirst("X-Filename");
            // Creating docs 
            File dir = new File("docs");
            if (!dir.exists()) dir.mkdir();

            // Create unique file
              String fileName = "doc_" + System.currentTimeMillis() + ".txt";
              if (filename != null) {
            fileName = filename;
        }
          
            File file = new File(dir, fileName);

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(exchange.getRequestBody())
            );
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));

            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
                indexLine(line, fileName); 
            }

            br.close();
            bw.close();

            String response = "File uploaded and indexed successfully";
            exchange.sendResponseHeaders(200, response.length());
            exchange.getResponseBody().write(response.getBytes());
            exchange.getResponseBody().close();
        }
    }

    // ================= SEARCH HANDLER =================
    static class SearchHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {

            addCORS(exchange);

            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            String query = exchange.getRequestURI().getQuery();
            if (query == null || !query.contains("=")) {
                exchange.sendResponseHeaders(400, -1);
                return;
            }

            String keyword = query.split("=")[1]
                    .replaceAll("[^a-zA-Z]", "")
                    .toLowerCase();

            String response;
            if (index.containsKey(keyword)) {
                response = "Found in files: " + index.get(keyword);
            } else {
                response = "No documents found";
            }

            exchange.sendResponseHeaders(200, response.length());
            exchange.getResponseBody().write(response.getBytes());
            exchange.getResponseBody().close();
        }
    }

    static void indexLine(String line, String fileName) {
        String[] words = line.split("\\s+");

        for (String word : words) {
            word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();
            if (word.isEmpty()) continue;

            if (index.containsKey(word)) {
                List<String> list = index.get(word);
                if (!list.contains(fileName)) {
                    list.add(fileName);
                }
            } else {
                List<String> list = new ArrayList<>();
                list.add(fileName);
                index.put(word, list);
            }
        }
    }
}
