package org.example.domaine.model;

import org.example.domaine.enums.HitmanType;

import java.util.UUID;

public class Hitman {

    private String ref;
    private String name;
    private HitmanType type;

    public Hitman(String name, HitmanType type) {
        this.ref = UUID.randomUUID().toString();
        this.name = name;
        this.type = type;
    }

    public String toString() {
        return "Hitman [ref=" + ref + ", name=" + name + ", kill method =" + type + "]";
    }
}
