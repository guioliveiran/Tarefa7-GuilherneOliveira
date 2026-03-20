public class Curso {
    private String nome;
    private Double cargaHoraria;
    private Docente coordenador;

    public Double getCargaHoraria() {
        return cargaHoraria;
    }

    public Docente getCoordenador() {
        return coordenador;
    }

    public String getNome() {
        return nome;
    }

    public void setCargaHoraria(Double cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public void setCoordenador(Docente coordenador) {
        this.coordenador = coordenador;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
