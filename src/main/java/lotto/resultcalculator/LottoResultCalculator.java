package lotto.resultcalculator;

import java.util.List;
import lotto.Lotto;
import lotto.LottoResult;

public interface LottoResultCalculator {
    LottoResult calculate(List<Lotto> purchasedLottos, List<Integer> winningNumbers, int bonusNumber);
}
