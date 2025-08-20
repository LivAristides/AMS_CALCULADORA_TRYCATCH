
//vai chamar quando ocorrer um erro -- chama a super classe 
public class CalculadoraException extends RuntimeException{
    public CalculadoraException (String mensagem){
        super(mensagem);
    }
}
