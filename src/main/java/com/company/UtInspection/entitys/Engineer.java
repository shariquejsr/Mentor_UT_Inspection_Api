package com.company.UtInspection.entitys;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "engineers")
public class Engineer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String password;
    private String email;
    private String role;

    @Enumerated(EnumType.STRING)
    private Department department;

    public String getName() {
        return this.name;
    }

    public Integer getId() {
        return id;
    }
}
