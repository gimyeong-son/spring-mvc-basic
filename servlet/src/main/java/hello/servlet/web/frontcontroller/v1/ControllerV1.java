package hello.servlet.web.frontcontroller.v1;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * 프론트 컨트롤러 패턴의 특징
 * - 프론트 컨트롤러 서블릿 하나로 클라이언트의 요청을 받음
 * - 프론트 컨트롤러가 요청에 맞는 컨트롤러를 찾아서 호출
 * - 입구를 하나로
 * - 공통 처리 가능
 * - 프론트 컨트롤러를 제외한 나머지 컨트롤러는 서블릿을 사용하지 않아도 됨
 */
public interface ControllerV1 {

    void process(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException;
}