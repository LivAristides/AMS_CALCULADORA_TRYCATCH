

public class CalculadoraService {
   public double calcular (double a, double b, String operacao){
    switch (operacao) {
        case "+":
            return a+b;

             case "-":
            return a-b; 

             case "*":
            return a*b;

             case "/":
           if(b==0){
            throw new CalculadoraException("Não é possivel dividir por 0");
           } else {
            return a/b;
           }

    
        default:
            throw new CalculadoraException("Operação inválida") ;
    }
   } 
}
