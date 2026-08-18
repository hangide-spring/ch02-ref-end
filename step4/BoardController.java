package step4;

@Controller
public class BoardController {

    private final BoardService boardService;

    // 이 생성자를 우리가 호출하는 코드는 어디에도 없다.
    // 컨테이너가 만들어 둔 BoardService 싱글톤을 찾아서 넣어준다(의존성 주입).
    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @RequestMapping(uri = "/list")
    public void list() {
        System.out.println("목록: " + boardService.findAll());
    }

    @RequestMapping(uri = "/insert")
    public void insert() {
        System.out.println("insert 호출됨");
    }
}
