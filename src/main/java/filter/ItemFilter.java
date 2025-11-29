package filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter("/item_details")
public class ItemFilter extends HttpFilter {
    @Override
    public void doFilter(ServletRequest req,
                         ServletResponse resp,
                         FilterChain chain) throws IOException, ServletException {
        if (!req.getParameterMap().isEmpty()){
            chain.doFilter(req, resp);
        }
        else {
            String contextPath = ((HttpServletRequest) req).getContextPath();
            ((HttpServletResponse) resp).sendRedirect(contextPath + "/items");
        }
    }

}
