package step4;

import java.lang.reflect.Method;
import java.util.List;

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
