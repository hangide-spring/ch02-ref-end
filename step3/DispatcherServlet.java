package step3;

import java.lang.reflect.Method;
import java.util.List;

// 요청 uri 를 등록된 객체들의 @RequestMapping 과 비교해
// 일치하는 메서드를 호출한다. 스프링 DispatcherServlet 의 축소판.
public class DispatcherServlet {

    public static void handle(List<Object> instances, String uri) {
        for (Object instance : instances) {
            Method[] methods = instance.getClass().getDeclaredMethods();
            for (Method method : methods) {
                RequestMapping rm = method.getDeclaredAnnotation(RequestMapping.class);
                if (rm == null) {
                    continue;
                }

                System.out.println("매핑 검사: " + rm.uri() + " -> " + method.getName() + "()");

                if (rm.uri().equals(uri)) {
                    System.out.println("uri 일치! " + method.getName() + "() 호출");
                    try {
                        method.invoke(instance);
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
