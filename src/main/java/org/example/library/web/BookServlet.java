package org.example.library.web;

import org.example.library.model.Book;
import org.example.library.service.BookService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Handles the Books page: list, search (GET), add and delete (POST).
 */
@WebServlet("/books")
public class BookServlet extends HttpServlet {

    private BookService bookService;

    @Override
    public void init() {
        // Get the shared BookService created by AppContextListener
        bookService = (BookService) getServletContext().getAttribute("bookService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String q = req.getParameter("q");
        String type = req.getParameter("type");
        String msg = req.getParameter("msg");

        List<Book> books;
        if (q == null || q.isBlank()) {
            books = bookService.getAllBooks();
        } else if ("author".equals(type)) {
            books = bookService.searchByAuthor(q);
        } else if ("genre".equals(type)) {
            books = bookService.searchByGenre(q);
        } else {
            books = bookService.searchByTitle(q);
        }

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
        out.println("<title>Library Management System</title>");
        out.println("<style>");
        out.println("body{font-family:Arial,sans-serif;max-width:900px;margin:30px auto;padding:0 15px;}");
        out.println("h1{color:#1a4f8b;} table{width:100%;border-collapse:collapse;margin-top:15px;}");
        out.println("th,td{border:1px solid #ccc;padding:8px;text-align:left;}");
        out.println("th{background:#1a4f8b;color:#fff;} form{margin:12px 0;}");
        out.println("input,select,button{padding:6px;margin:3px;} .msg{color:green;font-weight:bold;}");
        out.println("</style></head><body>");

        out.println("<h1>Library Management System</h1>");
        if (msg != null && !msg.isBlank()) {
            out.println("<p class='msg'>" + escape(msg) + "</p>");
        }

        out.println("<h3>Search Books</h3>");
        out.println("<form method='get' action='books'>");
        out.println("<input name='q' placeholder='Search text' value='" + escape(q == null ? "" : q) + "'>");
        out.println("<select name='type'><option value='title'>Title</option>"
                + "<option value='author'>Author</option><option value='genre'>Genre</option></select>");
        out.println("<button type='submit'>Search</button> <a href='books'>Show all</a>");
        out.println("</form>");

        out.println("<h3>Add a Book</h3>");
        out.println("<form method='post' action='books'>");
        out.println("<input type='hidden' name='action' value='add'>");
        out.println("<input name='id' placeholder='ID (number)' required>");
        out.println("<input name='title' placeholder='Title' required>");
        out.println("<input name='author' placeholder='Author' required>");
        out.println("<input name='isbn' placeholder='ISBN' required>");
        out.println("<input name='genre' placeholder='Genre' required>");
        out.println("<button type='submit'>Add Book</button>");
        out.println("</form>");

        out.println("<h3>Books (" + books.size() + ")</h3>");
        if (books.isEmpty()) {
            out.println("<p>No books found.</p>");
        } else {
            out.println("<table><tr><th>ID</th><th>Title</th><th>Author</th><th>ISBN</th>"
                    + "<th>Genre</th><th>Status</th><th>Action</th></tr>");
            for (Book b : books) {
                out.println("<tr>");
                out.println("<td>" + b.getId() + "</td>");
                out.println("<td>" + escape(b.getTitle()) + "</td>");
                out.println("<td>" + escape(b.getAuthor()) + "</td>");
                out.println("<td>" + escape(b.getIsbn()) + "</td>");
                out.println("<td>" + escape(b.getGenre()) + "</td>");
                out.println("<td>" + (b.isAvailable() ? "Available" : "Issued") + "</td>");
                out.println("<td><form method='post' action='books' style='margin:0'>"
                        + "<input type='hidden' name='action' value='delete'>"
                        + "<input type='hidden' name='id' value='" + b.getId() + "'>"
                        + "<button type='submit'>Delete</button></form></td>");
                out.println("</tr>");
            }
            out.println("</table>");
        }
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        String message;

        try {
            int id = Integer.parseInt(req.getParameter("id").trim());

            if ("add".equals(action)) {
                if (bookService.findBookById(id) != null) {
                    message = "Book ID already exists.";
                } else {
                    bookService.addBook(new Book(id,
                            req.getParameter("title"),
                            req.getParameter("author"),
                            req.getParameter("isbn"),
                            req.getParameter("genre")));
                    message = "Book added successfully!";
                }
            } else if ("delete".equals(action)) {
                message = bookService.deleteBook(id) ? "Book deleted successfully!" : "Book not found.";
            } else {
                message = "Unknown action.";
            }
        } catch (NumberFormatException | NullPointerException e) {
            message = "Please enter a valid numeric ID.";
        }

        // Redirect so refreshing the page does not repeat the action
        resp.sendRedirect("books?msg=" + URLEncoder.encode(message, StandardCharsets.UTF_8));
    }

    // Stops user text from being treated as HTML (basic XSS protection)
    private String escape(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("&", "&amp;").replace("<", "&lt;")
                   .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}