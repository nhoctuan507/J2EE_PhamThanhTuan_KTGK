package PhamThanhTuan_2280603575.PhamThanhTuan.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long role_id;

    @Column(nullable = false, unique = true)
    private String name;

    @ManyToMany(mappedBy = "roles")
    private Set<Student> students;

    // Constructors, Getters, Setters
    public Role() {}

    public Role(String name) {
        this.name = name;
    }

    public Long getRole_id() { return role_id; }
    public void setRole_id(Long role_id) { this.role_id = role_id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Set<Student> getStudents() { return students; }
    public void setStudents(Set<Student> students) { this.students = students; }
}
