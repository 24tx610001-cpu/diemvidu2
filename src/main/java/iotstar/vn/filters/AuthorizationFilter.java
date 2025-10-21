package iotstar.vn.filters;

import java.io.IOException;

import iotstar.vn.models.UserModel;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Filter này dùng để phân quyền truy cập vào các trang admin.
 */
@WebFilter(urlPatterns = "/admin/*")
public class AuthorizationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        // Chuyển đổi request và response sang kiểu HttpServlet
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        
        // Lấy session hiện tại, không tạo mới nếu chưa có
        HttpSession session = req.getSession(false);
        
        // Lấy thông tin người dùng từ session
        UserModel user = (session != null) ? (UserModel) session.getAttribute("account") : null;

        // Bắt đầu kiểm tra quyền
        if (user == null) {
 
            resp.sendRedirect(req.getContextPath() + "/login");
        } else if (!user.isAdmin()) {

            resp.sendRedirect(req.getContextPath() + "/home?message=not-permission");
        } else {

            chain.doFilter(request, response);
        }
    }
}
