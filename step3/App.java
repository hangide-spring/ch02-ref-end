package step3;

import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        // step2 에서는 BoardController 를 우리가 new 했다.
        // 이제는 그것마저 컴포넌트 스캔이 대신한다.
        List<Object> instances = ComponentScan.scan();

        System.out.println("--------------------------------");

        DispatcherServlet.handle(instances, "/delete");
    }
}
