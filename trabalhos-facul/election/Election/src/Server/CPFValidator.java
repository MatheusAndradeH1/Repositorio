package Server;

import java.util.List;

public class CPFValidator {

    public static boolean isValid(String cpf, List registeredVoters){
        return !cpf.isBlank() && !registeredVoters.contains(cpf);
    }
}
