package step4;

import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        // 스캔 + 싱글톤 등록 + 의존성 주입까지 컨테이너가 한 번에 한다
        List<Object> instances = ComponentScan.scan();

        System.out.println("--------------------------------");

        DispatcherServlet.handle(instances, "/list");
    }
}
