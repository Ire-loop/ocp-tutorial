package validator;

import validator.method.Validator;

import java.util.List;

public class ValidatorService {
    public boolean isPaymentValid(
            List<Validator> validatorList
    ) {
        for (Validator validator : validatorList) {
            if (!validator.isValid()) return false;
        }

        return true;
    }
}
