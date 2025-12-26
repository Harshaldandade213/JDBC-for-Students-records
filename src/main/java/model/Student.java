package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="StudentTable")

public class Student {
    @Id
    private Integer Sid;
    private String Name;
    private String city;

    public Student() {
        System.out.println(" zero param Student Constructor");
    }

    public void setSid(Integer sid) {
        Sid = sid;
    }
    public Integer getSid() {
        return Sid;
    }
    public void setName(String name) {
        Name = name;

    }
    public String getName() {
        return Name;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public String getCity() {
        return city;

    }
}
