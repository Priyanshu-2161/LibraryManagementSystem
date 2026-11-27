package org.example.library.web;

import org.example.library.service.BookService;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

/**
 * Runs once when the web app starts.
 * Creates a single shared BookService so all pages see the same books.
 */
@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        event.getServletContext().setAttribute("bookService", new BookService());
    }
}