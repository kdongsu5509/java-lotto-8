package lotto;

import java.util.List;
import lotto.issuer.LottoIssuer;

public class LottoFacade {

    private final LottoIssuer issuer;

    public LottoFacade(LottoIssuer issuer) {
        this.issuer = issuer;
    }

    public void runLotto(int money, List<Integer> winningNumber, int bonusNumber) {
        List<Lotto> issuedLottos = issuer.issue(money);
    }
}
