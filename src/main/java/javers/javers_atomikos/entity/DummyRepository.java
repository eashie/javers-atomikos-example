package javers.javers_atomikos.entity;

import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@JaversSpringDataAuditable
@Repository
public interface DummyRepository extends JpaRepository<DummyObject, String> {
}
