package step2;

import java.lang.reflect.Method;

public class App {
    public static void main(String[] args) throws Exception {
        String uri = "/update";

        BoardController boardController = new BoardController();

        // step1 의 if 분기표가 사라졌다.
        // 리플렉션으로 메서드들을 훑고, @RequestMapping 의 uri 가 요청과 같으면 호출한다.
        Method[] methods = boardController.getClass().getDeclaredMethods();
        for (Method method : methods) {
            System.out.println("발견한 메서드: " + method.getName());

            RequestMapping rm = method.getDeclaredAnnotation(RequestMapping.class);
            System.out.println("발견한 어노테이션 : "+rm);

            // 어노테이션이 안 붙은 메서드는 null 이 온다
            if (rm == null) {
                continue;
            }

            if (rm.uri().equals(uri)) {
                System.out.println("uri 일치! " + method.getName() + "() 호출");
                method.invoke(boardController);
                break;
            }
        }
    }
}
