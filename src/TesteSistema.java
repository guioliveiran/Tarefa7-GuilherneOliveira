void main(){

    Sistema s = new Sistema();

    Aluno a = new Aluno();
    a.setDataNascimento(LocalDate.of(2020, 1, 30));
    s.getPessoas().add(a);

    Docente d = new Docente();
    d.setDataNascimento(LocalDate.of(2021, 10, 30));
    d.setTitulacao(Titulacao.DOUTORADO);
    s.getPessoas().add(d);

    TecnicoAdministrativo ta = new TecnicoAdministrativo();
    ta.setDataNascimento(LocalDate.of(2022, 10, 30));
    ta.setTitulacao(Titulacao.DOUTORADO);
    ta.setSalario(1000.00);
    s.getPessoas().add(ta);

    IO.println(s.calculaTotalIncentivoQualifiacao());
    IO.println(s.calculaMediaIdade());


}
