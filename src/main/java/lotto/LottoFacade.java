package lotto;

import java.util.List;
import lotto.issuer.LottoIssuer;
import lotto.resultcalculator.LottoResultCalculator;

public class LottoFacade {

    private final LottoIssuer issuer;
    private final LottoResultCalculator resultCalculator;

    public LottoFacade(LottoIssuer issuer, LottoResultCalculator resultCalculator) {
        this.issuer = issuer;
        this.resultCalculator = resultCalculator;
    }

    public LottoResult runLotto(int money, List<Integer> winningNumber, int bonusNumber) {
        List<Lotto> issuedLottos = issuer.issue(money);
        return resultCalculator.calculate(issuedLottos, winningNumber, bonusNumber);
    }
}
