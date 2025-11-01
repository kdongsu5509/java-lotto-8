package lotto;

import lotto.ui.Input;
import lotto.util.Converter;
import lotto.util.Validator;

public class Application {
    public static void main(String[] args) {
        Converter converter = new Converter();
        Validator validator = new Validator();

        Input input = new Input(converter, validator);

        input.inputBuyingAmount();
    }
}
