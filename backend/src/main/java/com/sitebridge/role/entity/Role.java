package com.sitebridge.role.entity;


import com.sitebridge.role.RoleName;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private Byte id;

    @Enumerated(EnumType.STRING)
    @Column(name = "name", nullable = false, unique = true, length = 50 )
    private RoleName name;

    @Column(name = "description", length = 255)
    private String description;

    protected Role() {
        // Required by JPA
    }

    public Role(Byte id, RoleName name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Byte getId() {
        return id;
    }

    public RoleName getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Role role)) {
            return false;
        }

        return id != null && Objects.equals(id, role.id);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
