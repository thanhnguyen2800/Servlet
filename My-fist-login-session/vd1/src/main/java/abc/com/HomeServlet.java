package abc.com;   // package phải đúng với cấu trúc thư mục

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")   // ánh xạ URL: /vd1/home
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // forward sang trang JSP
        req.getRequestDispatcher("home.jsp").forward(req, resp);
    }
}
