public abstract class Funcionario extends Pessoa {
    protected Titulacao titulacao;
    protected Double salario;
    protected String localTrabalho;

    public abstract Double calcularIncentivoBonificacao();

    public String getLocalTrabalho() {
        return localTrabalho;
    }

    public Double getSalario() {
        return salario;
    }

    public Titulacao getTitulacao() {
        return titulacao;
    }

    public void setLocalTrabalho(String localTrabalho) {
        this.localTrabalho = localTrabalho;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public void setTitulacao(Titulacao titulacao) {
        this.titulacao = titulacao;
    }
}
