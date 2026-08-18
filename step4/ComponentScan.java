package step4;

import java.io.File;
import java.lang.reflect.Constructor;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ComponentScan {

    public static List<Object> scan() throws Exception {

        // 1. 컴포넌트 클래스 찾기
        List<Class<?>> classes = findComponents();

        // 2. IoC 컨테이너 만들기
        List<Object> beans = new ArrayList<>();

        // 3. 혼자 만들 수 있는 객체 등록
        registerIndependentBeans(classes, beans);

        // 4. 의존성이 필요한 객체 등록
        registerDependentBeans(classes, beans);

        return beans;
    }

    // @Controller, @Service가 붙은 클래스 찾기
    private static List<Class<?>> findComponents() throws Exception {

        List<Class<?>> classes = new ArrayList<>();

        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();

        URL packageUrl = classLoader.getResource("step4");
        File packageDir = new File(packageUrl.toURI());

        for (File file : packageDir.listFiles()) {

            System.out.println("발견한 파일: " + file.getName());

            if (!file.getName().endsWith(".class")) {
                continue;
            }

            String className = "step4." + file.getName().replace(".class", "");

            Class<?> cls = Class.forName(className);

            if (cls.isAnnotationPresent(Controller.class)
                    || cls.isAnnotationPresent(Service.class)) {

                classes.add(cls);
            }
        }

        return classes;
    }

    // 의존성이 없는 객체 먼저 생성
    private static void registerIndependentBeans(
            List<Class<?>> classes,
            List<Object> beans) throws Exception {

        for (Class<?> cls : classes) {

            Constructor<?> constructor = cls.getDeclaredConstructors()[0];

            if (constructor.getParameterCount() == 0) {

                Object bean = constructor.newInstance();
                beans.add(bean);
                System.out.println(
                        "등록: " + cls.getSimpleName());
            }
        }
    }

    // 다른 객체를 필요로 하는 객체 생성
    private static void registerDependentBeans(List<Class<?>> classes,List<Object> beans) throws Exception {

        for (Class<?> cls : classes) {
            Constructor<?> constructor = cls.getDeclaredConstructors()[0];
            if (constructor.getParameterCount() == 0) {
                continue;
            }

            Class<?> needType = constructor.getParameterTypes()[0];
            Object dependency = findBean(beans, needType);

            if (dependency != null) {
                Object bean = constructor.newInstance(dependency);
                beans.add(bean);
                System.out.println("등록: " + cls.getSimpleName()+ " (" + needType.getSimpleName() + " 주입)");
            }
        }
    }

    // IoC 컨테이너에서 필요한 타입의 객체 찾기
    private static Object findBean(
            List<Object> beans,
            Class<?> needType) {

        for (Object bean : beans) {

            if (needType.isInstance(bean)) {
                return bean;
            }
        }

        return null;
    }
}