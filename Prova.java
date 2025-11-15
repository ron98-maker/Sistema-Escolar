class Prova implements IAvaliacao {
    private String disciplina;
    private double nota;
    
    public Prova(String disciplina, double nota) {
        this.disciplina = disciplina;
        this.nota = nota;
    }
    
    @Override
    public void avaliar() {
        System.out.println("Prova de " + disciplina + " - Nota: " + nota);
        if (nota >= 7.0) {
            System.out.println("Status: APROVADO");
        } else {
            System.out.println("Status: REPROVADO");
        }
    }
}