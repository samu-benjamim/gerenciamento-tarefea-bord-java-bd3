package org.example.persistence.entity;

import java.util.List;

public class BoardEntity {
    private long id;

    private String name;

    private List<ColumnEntity> columns;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<ColumnEntity> getColumns() {
        return columns;
    }

    public void setColumns(List<ColumnEntity> columns) {
        this.columns = columns;
    }

    @Override
    public String toString() {
        return "Board\n{\n" +
                "   id=" + id + ",\n" +
                "   name=" + name +
                "\n}\n";
    }
}
