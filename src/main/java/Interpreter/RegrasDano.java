package Interpreter;

public class RegrasDano {

    public static String formulaAtaqueNormal = "dadoArma + modificadorAtributo";

    public static String formulaAtaqueCritico = "dadoArma * 2 + modificadorAtributo";

    public static double calcularDanoNormal(double dadoArma, double modificadorAtributo) {
        String expressao = formulaAtaqueNormal;

        expressao = expressao.replace("dadoArma", Double.toString(dadoArma));
        expressao = expressao.replace("modificadorAtributo", Double.toString(modificadorAtributo));

        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);

        return interpretador.interpretar();
    }

    public static double calcularDanoCritico(double dadoArma, double modificadorAtributo) {
        String expressao = formulaAtaqueCritico;

        expressao = expressao.replace("dadoArma", Double.toString(dadoArma));
        expressao = expressao.replace("modificadorAtributo", Double.toString(modificadorAtributo));

        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);

        return interpretador.interpretar();
    }
}