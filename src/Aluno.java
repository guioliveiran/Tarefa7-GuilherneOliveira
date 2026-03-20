public class Aluno extends Pessoa {
    private Integer matricula;
    private Double crg;
    private Docente orientadorr;

    public Double getCrg() {
        return crg;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public Docente getOrientadorr() {
        return orientadorr;
    }

    public void setCrg(Double crg) {
        this.crg = crg;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public void setOrientadorr(Docente orientadorr) {
        this.orientadorr = orientadorr;
    }
}
