package abc.com;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/welcome") 
public class WelcomeCookieServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        Cookie[] cookies = req.getCookies();
        String user = null;

        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("user".equals(c.getName())) {
                    user = c.getValue();
                    break;
                }
            }
        }

        if (user != null) {
            resp.getWriter().println("Welcome " + user + " with Cookie!");
        } else {
            resp.getWriter().println("No user cookie found. Please login again.");
        }
    }
}
