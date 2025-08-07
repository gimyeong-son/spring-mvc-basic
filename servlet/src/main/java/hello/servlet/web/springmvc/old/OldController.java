package hello.servlet.web.springmvc.old;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

// @Component => OldController 빈 생성 해당 빈의 이름을 /springmvc/old-controller로 설정 url과 동일
@Component("/springmvc/old-controller")
public class OldController implements Controller {

    @Override
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        System.out.println("OldController.handleRequest");
        return new ModelAndView("new-form");
    }
}

/**
 * 이 컨트롤러가 호출되려면 다음 2가지가 필요하다.
 * 1. HandlerMapping
 * - 핸들러 매핑에서 이 컨트롤러를 찾을 수 있어야 한다.
 * - 예) 스프링 빈의 이름으로 핸들러를 찾을 수 있는 핸들러 매핑이 필요하다.
 * 2. HandlerAdapter
 * - 핸들러 매핑을 통해서 찾은 핸들러를 실행할 수 있는 핸들러 어탭터가 필요하다.
 * - 예) Controller 인터페이스를 실행할 수 있는 핸들러 어댑터를 찾고 실행해야 한다.
 *
 * 스프링 부트가 자동 등록하는 핸들러 매핑과 핸들러 어댑터 (아래보다 더 많음)
 * HandlerMapping
 * 0 = RequestMappingHandlerMapping : 애노테이션 기반의 컨트롤러인 @RequestMapping에서 사용
 * 1 = BeanNameUrlHandlerMapping    : 스프링 빈의 이름으로 핸들러를 찾는다.
 * - 들어오면 @RequestMapping("/springmvc/old-controller") 어노테이션을 찾음 없으면 그다음에 이름으로 찾음
 * - /springmvc/old-controller의 url로 들어오면 똑같은 이름의 스프링 빈을 찾는다.
 *
 * HandlerAdapter
 * 0 = RequestMappingHandlerAdapter   : 애노테이션 기반의 컨트롤러인 @RequestMapping에서 사용
 * 1 = HttpRequestHandlerAdapter      : HttpRequestHandler 처리
 * 2 = SimpleControllerHandlerAdapter : Controller 인터페이스(애노테이션X, 과거에 사용) 처리
 *
 * 뷰 리졸버 - InternalResourceViewResolver
 * - 스프링 부트는 InternalResourceViewResolver 뷰 리졸버를 자동으로 등록한다.
 * - application.properties에 등록한 설정 정보를 사용해서 등록한다.
 *
 * application.properties
 * - spring.mvc.view.prefix=/WEB-INF/views/
 * - spring.mvc.view.suffix=.jsp
 * 권장하지 않지만 설정 없이 전체 경로를 주어도 동작하기는 한다.
 *
 * 스프링 부트가 자동 등록하는 뷰 리졸버 (실제로는 더 많음)
 * 1 = BeanNameViewResolver         : 빈 이름으로 뷰를 찾아서 반환한다. (예: 엑셀 파일 생성 기능에 사용)
 * 2 = InternalResourceViewResolver : JSP를 처리할 수 있는 뷰를 반환한다.
 */