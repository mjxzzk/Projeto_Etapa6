package br.com.pi.model;

public class Produto {
    private Integer id;
    private String nome;
    private String categoria;
    private Integer unidades;

    public Produto(Integer id, String nome, String categoria, Integer unidades) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.unidades = unidades;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public Integer getUnidades() { return unidades; }
    public void setUnidades(Integer unidades) { this.unidades = unidades; }

    @Override
    public String toString() {
        return "Produto{id=" + id + ", nome='" + nome + "', categoria='" +
                categoria + "', unidades=" + unidades + "}";
    }
}
