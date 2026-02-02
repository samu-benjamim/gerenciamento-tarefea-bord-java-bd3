package org.example.persistence.entity;

import java.time.OffsetDateTime;

public class CardEntity {
    private long id;
    private long column_id;
    private String titulo;
    private String descricao;
    private OffsetDateTime dataCriacao;
    private boolean bloqueado;
    private String descricaoBloqueado;

    @Override
    public String toString() {
        return "CardEntity{" +
                "id=" + id +
                ", column_id=" + column_id +
                ", titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", dataCriacao=" + dataCriacao +
                ", bloqueado=" + bloqueado +
                ", descricaoBloqueado='" + descricaoBloqueado + '\'' +
                '}';
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getColumn_id() {
        return column_id;
    }

    public void setColumn_id(long column_id) {
        this.column_id = column_id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public OffsetDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(OffsetDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    public String getDescricaoBloqueado() {
        return descricaoBloqueado;
    }

    public void setDescricaoBloqueado(String descricaoBloqueado) {
        this.descricaoBloqueado = descricaoBloqueado;
    }
}
