package model;

public class Aluno {
    private String nome;
    private String comentario;

    public Aluno(String nome, String comentario) {
        this.nome = nome;
        this.comentario = comentario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", comentario='" + comentario + '\'' +
                '}';
    }
}
