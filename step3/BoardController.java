package step3;

// 이제 개발자는 어노테이션을 붙이기만 한다.
// 이 클래스를 new 하는 코드는 어디에도 없다 — 컴포넌트 스캔이 대신 만든다.
@Controller
public class BoardController {

    @RequestMapping(uri = "/insert")
    public void insert() {
        System.out.println("insert 호출됨");
    }

    @RequestMapping(uri = "/update")
    public void update() {
        System.out.println("update 호출됨");
    }

    @RequestMapping(uri = "/delete")
    public void delete() {
        System.out.println("delete 호출됨");
    }
}
