package spring.jdbc;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("ApplicationContext.xml");

        EmpDao dao = (EmpDao) context.getBean("EmpDao");

        dao.inserttest(101, "raju", 5000);
    }
}