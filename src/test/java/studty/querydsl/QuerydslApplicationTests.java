package studty.querydsl;

import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import studty.querydsl.entity.Hello;
import studty.querydsl.entity.QHello;

import static org.assertj.core.api.Assertions.*;

@Transactional
@SpringBootTest
class QuerydslApplicationTests {

	@Autowired
	EntityManager em;

	@Test
	void contextLoads() {
		 studty.querydsl.entity.Hello hello = new Hello();
		 em.persist(hello);


		JPAQueryFactory query = new JPAQueryFactory(em);
		QHello qHello = QHello.hello; //


		studty.querydsl.entity.Hello result = query //쿼리량 관련된거는 Q타입을 넣어야함
				.selectFrom(qHello)
				.fetchOne();
		assertThat(result).isEqualTo(hello);
		assertThat(result.getId()).isEqualTo(hello.getId());
	}

}
