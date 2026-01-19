package javers.javers_atomikos;

import java.util.List;

import org.hibernate.service.spi.InjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

import javers.javers_atomikos.entity.DummyObject;
import javers.javers_atomikos.entity.DummyRepository;

@SpringBootTest
class JaversAtomikosApplicationTests {
	@Autowired
	DummyRepository dummyRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void test() {
		DummyObject dummyObject = new DummyObject();
		dummyObject.id="foo";
		dummyRepository.save(dummyObject);
		dummyObject.name="bar";
		dummyRepository.save(dummyObject);
		List<DummyObject> all = dummyRepository.findAll();
		DummyObject dummyObject1 = all.get(0);
		Assert.notNull(dummyObject1,"is null");
		Assert.hasLength(dummyObject1.name,"is null");
	}

}
