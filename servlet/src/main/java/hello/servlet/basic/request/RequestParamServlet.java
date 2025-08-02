package hello.servlet.basic.request;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
/** HTTP 요청시 주로 사용하는 3가지 방법
 * 1. GET - 쿼리 파라미터
 * - /url ?username=hello&age=20
 * - 메시지 바디 없이 URL의 쿼리 파라미터에 데이터를 포함해서 전달
 * - 예) 검색, 필터, 페이징등에서 많이 사용하는 방식
 *
 * 2. POST - HTML Form
 * - content-type: application/x-www-form-urlencoded
 * - 메시지 바디에 쿼리 파라미터 형식으로 전달 username=hello&age=20
 * - 예) 회원 가입, 상품 주문, HTML Form 사용
 *
 * 3. HTTP message body
 * - HTTP API에서 주로 사용, JSON, XML, TEXT
 * - 데이터 형식은 주로 JSON 사용
 * - POST, PUT, PATCH
 */
/**
 * 1. 파라미터 전송 기능
 * html://localhost:8080/request-param?username=hello&age=20
 */
@WebServlet(name = "requestParamServlet", urlPatterns = "/request-param")
public class RequestParamServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("RequestParamServlet.service");
        System.out.println("[전체 파라미터 조회] - start");
        request.getParameterNames().asIterator()
                        .forEachRemaining(paramName -> // username = hello 즉 파라미터 이름과 값
                                System.out.println(paramName + "=" + request.getParameter(paramName)));

        System.out.println("[전체 파라미터 조회] - end");
        System.out.println();

        System.out.println("[단일 파라미터 조회]"); // 단하나의 값일 때만 사용 하나의 name이 여러 값을 가지면 반드시 request.getParameterValues 사용
        String username = request.getParameter("username");
        String age = request.getParameter("age");

        System.out.println("username = " + username);
        System.out.println("age = " + age);
        System.out.println();

        System.out.println("[이름이 같은 복수 파라미터 조회]");
        String[] usernames = request.getParameterValues("username");
        for(String name : usernames) {
            System.out.println("username = " + name);
        }

        response.getWriter().write("ok");
    }
}
