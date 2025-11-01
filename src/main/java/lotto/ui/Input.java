package lotto.ui;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Input {

    private static final String BUYING_AMOUNT_INPUT_DESCRIPTION = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBER_INPUT_DESCRIPTION = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_INPUT_DESCRIPTION = "보너스 번호를 입력해 주세요.";

    private final BuyingAmountEnsurer buyingAmountEnsurer;
    private final WinningNumberEnsurer winningNumberEnsurer;
    private final BonusNumberEnsurer bonusNumberEnsurer;

    public Input(BuyingAmountEnsurer buyingAmountEnsurer,
                 WinningNumberEnsurer winningNumberEnsurer, BonusNumberEnsurer bonusNumberEnsurer) {
        this.buyingAmountEnsurer = buyingAmountEnsurer;
        this.winningNumberEnsurer = winningNumberEnsurer;
        this.bonusNumberEnsurer = bonusNumberEnsurer;
    }

    public Integer inputBuyingAmount() {
        System.out.println(BUYING_AMOUNT_INPUT_DESCRIPTION);
        String userInput = Console.readLine().trim();
        return buyingAmountEnsurer.executeWithRetry(userInput);
    }

    public List<Integer> inputWinningNumber() {
        System.out.println(WINNING_NUMBER_INPUT_DESCRIPTION);
        String userInput = Console.readLine().trim();
        return winningNumberEnsurer.executeWithRetry(userInput);
    }

    private int inputBonusNumber(List<Integer> winningNumber) {
        System.out.println(BONUS_NUMBER_INPUT_DESCRIPTION);
        String userInput = Console.readLine().trim();
        return bonusNumberEnsurer.executeWithRetry(userInput, winningNumber);
    }
}
