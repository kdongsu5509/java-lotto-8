package lotto.ui;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.Converter;
import lotto.util.Validator;

public class Input {

    private static final String BUYING_AMOUNT_INPUT_DESCRIPTION = "구입금액을 입력해 주세요.";

    private final Converter converter;
    private final Validator validator;

    public Input(Converter converter, Validator validator) {
        this.converter = converter;
        this.validator = validator;
    }


    public Integer inputBuyingAmount() {
        System.out.println(BUYING_AMOUNT_INPUT_DESCRIPTION);
        String userInput = Console.readLine().trim();

        // 최소한의 방어 로직
        if (userInput.isBlank()) {
            throw new IllegalArgumentException();
        }

        Integer buyingAmount = converter.convertToInteger(userInput);

        return validator.validateBuyingAmount(buyingAmount);
    }
}