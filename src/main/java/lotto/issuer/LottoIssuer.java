package lotto.issuer;

import java.util.List;
import lotto.Lotto;

public interface LottoIssuer {
    List<Lotto> issue(int money);
}
