package step4;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// @Controller 와 마찬가지로 "이 클래스를 객체로 등록하라"는 표시.
// 스프링은 역할에 따라 이름만 다른 스테레오타입 어노테이션을 여러 개 제공한다.
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Service {
}
