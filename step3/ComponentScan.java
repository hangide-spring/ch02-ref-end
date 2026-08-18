package step3;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

// 패키지 폴더의 .class 파일을 훑어 @Controller 가 붙은 클래스만
// 객체로 만들어 등록한다. 스프링 컴포넌트 스캔의 축소판.
public class ComponentScan {

    public static List<Object> scan() throws Exception {
        // step3 패키지 폴더의 위치를 클래스로더에게 물어본다
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        URL packageUrl = classLoader.getResource("step3");
        File packageDir = new File(packageUrl.toURI());

        List<Object> instances = new ArrayList<>();

        for (File file : packageDir.listFiles()) {
            System.out.println("발견한 파일/폴더: " + file.getName());

            if (!file.getName().endsWith(".class")) {
                continue;
            }

            // 파일명 -> 클래스명 (예: BoardController.class -> step3.BoardController)
            String className = "step3." + file.getName().replace(".class", "");
            Class<?> cls = Class.forName(className);

            // @Controller 가 붙은 클래스만 객체로 만든다
            if (cls.isAnnotationPresent(Controller.class)) {
                Object instance = cls.getDeclaredConstructor().newInstance();
                instances.add(instance);
                System.out.println("등록: " + cls.getSimpleName());
            }
        }

        return instances;
    }
}
