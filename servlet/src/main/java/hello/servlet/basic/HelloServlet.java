package hello.servlet.basic;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

// 서블릿 이름과 url 매핑은 중복되면 안된다.
@WebServlet(name = "helloServlet", urlPatterns = "/hello")
public class HelloServlet extends HttpServlet {

    // HTTP 요청을 통해 매핑된 URL이 호출되면 아래의 service 메서드가 호출된다.
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("HelloServlet.service");
        System.out.println("request = " + request);
        System.out.println("response = " + response);

        // 쿼리파라미터 값 읽기
        String username = request.getParameter("username");
        System.out.println("username = " + username);

        // 응답 메시지
        response.setContentType("text/plain");  // HTTP header의 Content-Type에 들어간다.
        response.setCharacterEncoding("utf-8"); // HTTP header의 Content-Type에 들어간다.
        response.getWriter().write("hello " + username); // HTTP body에 작성한다.
    }
}
