// שרת Java פשוט למשחק הפאג רץ בעיר (Java 18+)
// הרצה: java Server.java  ואז לפתוח http://localhost:8000
import com.sun.net.httpserver.*;
import java.io.*;
import java.nio.file.*;
public class Server {
  public static void main(String[] args) throws Exception {
    var server = HttpServer.create(new java.net.InetSocketAddress(8000), 0);
    server.createContext("/", ex -> {
      String p = ex.getRequestURI().getPath();
      if (p.equals("/")) p = "/index.html";
      Path f = Path.of(".." + p).normalize();
      if (!Files.exists(f)) { ex.sendResponseHeaders(404, -1); return; }
      byte[] data = Files.readAllBytes(f);
      ex.getResponseHeaders().set("Content-Type", p.endsWith(".html") ? "text/html; charset=utf-8" : "application/octet-stream");
      ex.sendResponseHeaders(200, data.length);
      ex.getResponseBody().write(data); ex.close();
    });
    server.start();
    System.out.println("המשחק רץ בכתובת http://localhost:8000");
  }
}
