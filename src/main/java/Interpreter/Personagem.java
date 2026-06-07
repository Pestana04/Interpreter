package Interpreter;

public class Personagem {

    private double dadoArma;
    private double modificadorAtributo;

    public double getDadoArma() {
        return dadoArma;
    }

    public void setDadoArma(double dadoArma) {
        this.dadoArma = dadoArma;
    }

    public double getModificadorAtributo() {
        return modificadorAtributo;
    }

    public void setModificadorAtributo(double modificadorAtributo) {
        this.modificadorAtributo = modificadorAtributo;
    }

    public double calcularDanoNormal() {
        return RegrasDano.calcularDanoNormal(this.dadoArma, this.modificadorAtributo);
    }

    public double calcularDanoCritico() {
        return RegrasDano.calcularDanoCritico(this.dadoArma, this.modificadorAtributo);
    }
}