public class TesteIMC {
    public static void main(String[] args) {
        double[] valores = {18.49,18.5,24.9,24.99,25,29.9,30,34.9,35,39.9,40};
        String[] esperado = {"Abaixo do peso","Peso normal","Peso normal","Peso normal","Sobrepeso","Sobrepeso","Obesidade grau 1","Obesidade grau 1","Obesidade grau 2","Obesidade grau 2","Obesidade grau 3"};
        for (int i=0;i<valores.length;i++) if (!esperado[i].equals(CalculadoraIMC.classificar(valores[i]))) throw new AssertionError(valores[i]);
        System.out.println("11 casos de classificação aprovados.");
    }
}
