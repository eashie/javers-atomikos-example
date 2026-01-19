package javers.javers_atomikos.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class DummyObject {
    @Id
    public String id;
    public String name;

}
