package step1;

public class App {
    public static void main(String[] args) {
        // 클라이언트가 보낸 요청 주소라고 가정한다
        String uri = "/insert";

        BoardController boardController = new BoardController();

        // 한계: uri -> 메서드 연결을 사람이 직접 나열한다.
        // 새 기능이 생길 때마다 여기에 else-if 를 계속 추가해야 한다.
        if (uri.equals("/insert")) {
            boardController.insert();
        } else if (uri.equals("/update")) {
            boardController.update();
        } else if (uri.equals("/delete")) {
            boardController.delete();
        }
    }
}
