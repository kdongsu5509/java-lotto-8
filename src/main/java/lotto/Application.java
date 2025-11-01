package lotto;

import lotto.ui.BonusNumberEnsurer;
import lotto.ui.BuyingAmountEnsurer;
import lotto.ui.Input;
import lotto.ui.WinningNumberEnsurer;
import lotto.util.Converter;
import lotto.util.Validator;

public class Application {
    public static void main(String[] args) {

        Converter converter = new Converter();
        Validator validator = new Validator();

        BonusNumberEnsurer bonusNumberEnsurer = new BonusNumberEnsurer(converter, validator);
        BuyingAmountEnsurer buyingAmountEnsurer = new BuyingAmountEnsurer(converter, validator);
        WinningNumberEnsurer winningNumberEnsurer = new WinningNumberEnsurer(converter, validator);

        Input input = new Input(buyingAmountEnsurer, winningNumberEnsurer, bonusNumberEnsurer);

        input.inputBuyingAmount();
    }
}
