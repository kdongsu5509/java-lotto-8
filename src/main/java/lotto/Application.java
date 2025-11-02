package lotto;

import lotto.ui.BonusNumberEnsurer;
import lotto.ui.Input;
import lotto.ui.MoneyEnsurer;
import lotto.ui.WinningNumberEnsurer;
import lotto.util.Converter;
import lotto.util.Validator;

public class Application {
    public static void main(String[] args) {

        Converter converter = new Converter();
        Validator validator = new Validator();

        BonusNumberEnsurer bonusNumberEnsurer = new BonusNumberEnsurer(converter, validator);
        MoneyEnsurer moneyEnsurer = new MoneyEnsurer(converter, validator);
        WinningNumberEnsurer winningNumberEnsurer = new WinningNumberEnsurer(converter, validator);

        Input input = new Input(moneyEnsurer, winningNumberEnsurer, bonusNumberEnsurer);

        input.inputMoney();
    }
}
