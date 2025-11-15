class Boletim {
    private double notaMatematica;
    private double notaPortugues;
    private double media;
    
    public Boletim(double notaMatematica, double notaPortugues) {
        this.notaMatematica = notaMatematica;
        this.notaPortugues = notaPortugues;
        this.media = (notaMatematica + notaPortugues) / 2;
    }
    
    public void exibirBoletim() {
        System.out.println("  Matemática: " + notaMatematica);
        System.out.println("  Português: " + notaPortugues);
        System.out.println("  Média: " + media);
    }
}