package abc.com;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/loginSession")
public class LoginSessionServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if ("nguyenthithanhnguyen".equals(user) && "123".equals(pass)) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            session.setMaxInactiveInterval(5*60);

            resp.sendRedirect(req.getContextPath() + "/welcome");
        } else {
            resp.getWriter().println("Login failed!");
        }
    }
}
