package org.example.persistence.entity;

import java.util.List;

public class ColumnEntity {
    private long id;
    private long board_id;
    private String name;
    private String type;
    private long orderIndex;
    private List<CardEntity> cards;

    @Override
    public String toString() {
        return "ColumnEntity{" +
                ", board_id=" + board_id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", orderIndex=" + orderIndex +
                ", cards=" + cards +
                '}';
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getBoard_id() {
        return board_id;
    }

    public void setBoard_id(long board_id) {
        this.board_id = board_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public long getOrderIndex() {
        return orderIndex;
    }

    public void setOrderIndex(long orderIndex) {
        this.orderIndex = orderIndex;
    }

    public List<CardEntity> getCards() {
        return cards;
    }

    public void setCards(List<CardEntity> cards) {
        this.cards = cards;
    }
}
