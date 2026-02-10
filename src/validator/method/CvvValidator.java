package validator.method;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CvvValidator implements Validator {
    private static final String CVV_REGEX = "^\\d{3,4}$";
    private final String cvv;

    public CvvValidator(String cvv) {
        this.cvv = cvv;
    }

    @Override
    public boolean isValid() {
        Pattern pattern = Pattern.compile(CVV_REGEX);
        Matcher matcher = pattern.matcher(cvv);
        return matcher.matches();
    }
}
