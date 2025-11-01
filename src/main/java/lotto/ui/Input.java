package lotto.ui;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import lotto.util.Converter;
import lotto.util.Validator;

public class Input {

    private static final String BUYING_AMOUNT_INPUT_DESCRIPTION = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBER_INPUT_DESCRIPTION = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_INPUT_DESCRIPTION = "보너스 번호를 입력해 주세요.";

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

        int buyingAmount = converter.convertToInteger(userInput);

        validator.validateBuyingAmount(buyingAmount);

        return buyingAmount;
    }

    public List<Integer> inputWinningNumber() {
        List<Integer> winningNumber = new ArrayList<>();

        System.out.println(WINNING_NUMBER_INPUT_DESCRIPTION);
        String userInput = Console.readLine().trim();

        if (userInput.isBlank()) {
            throw new IllegalArgumentException();
        }

        String[] split = userInput.split(",");
        for (String s : split) {
            winningNumber.add(converter.convertToInteger(s));
        }

        validator.validateWinningNumber(winningNumber);
        return winningNumber;
    }

    private int inputBonusNumber(List<Integer> winningNumber) {
        System.out.println(BONUS_NUMBER_INPUT_DESCRIPTION);
        String userInput = Console.readLine().trim();

        if (userInput.isBlank()) {
            throw new IllegalArgumentException();
        }

        int bonusNumber = converter.convertToInteger(userInput);

        validator.validateBonusNumber(bonusNumber, winningNumber);
        return bonusNumber;
    }
}
