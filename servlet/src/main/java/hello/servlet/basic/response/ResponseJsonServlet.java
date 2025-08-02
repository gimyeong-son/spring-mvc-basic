package hello.servlet.basic.response;

import com.fasterxml.jackson.databind.ObjectMapper;
import hello.servlet.basic.HelloData;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "responseJsonServlet", value = "/response-json")
public class ResponseJsonServlet extends HttpServlet {

    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Content-Type: application/json

        // 참고 : apllication/json은 스펙상 utf-8 형식을 사용하도록 정의되어 있다.
        //       그래서 스펙에서 charset=utf-8과 같은 추가 파라미터를 지원하지 않는다.
        //       "application/json;charset=utf-8" 이건 의미 없는 파라미터를 추가한 것이다.
        //       response.getWriter()를 사용하면 추가 파라미터를 자동으로 추가해버린다.
        //       이때는 response.getOutputStream()으로 출력하면 그런 문제가 해결된다.
        response.setHeader("content-type", "application/json");
        response.setCharacterEncoding("utf-8"); // getWriter()의 경우 필요, getOutputStream()의 경우 불필요

        HelloData helloData = new HelloData();
        helloData.setUsername("kim");
        helloData.setAge(20);

        // 객체를 JSON 형식으로 변환해서 전달해야 한다.
        // {"username":"kim", "age":20}
        String result = objectMapper.writeValueAsString(helloData);
        response.getWriter().write(result);
    }
}
