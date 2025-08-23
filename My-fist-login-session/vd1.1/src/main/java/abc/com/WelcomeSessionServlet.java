package abc.com;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/welcome") 
public class WelcomeSessionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false); // false = không tạo mới
        String user = (session != null) ? (String) session.getAttribute("user") : null;

        if (user != null) {
            resp.getWriter().println("Welcome (Session): " + user);
        } else {
            resp.sendRedirect("login.html");
        }
    }
}
