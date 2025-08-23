package abc.com;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import jakarta.servlet.annotation.*;

@WebServlet("/loginCookie")
public class LoginCookieServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if ("nguyenthithanhnguyen".equals(user) && "123".equals(pass)) {
            // Tạo cookie
            Cookie cookie = new Cookie("user", user);
            cookie.setMaxAge(60*5); // tồn tại 5 phút
            resp.addCookie(cookie);

            resp.sendRedirect(req.getContextPath() + "/welcome");
        } else {
            resp.getWriter().println("Login failed!");
        }
    }
}
