package proyecto.parkingservice.config;

import java.io.IOException;
import java.io.Reader;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public class MyBatisUtil {

    private static SqlSessionFactory sqlSessionFactory;

    static {
        try {

            String resource = "mybatis/mybatis-config.xml";

            Reader reader = Resources.getResourceAsReader(resource);

            sqlSessionFactory =
                    new SqlSessionFactoryBuilder().build(reader);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Error al cargar MyBatis", e);

        }
    }

    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }
}