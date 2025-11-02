package lotto;

import java.util.Map;
import lotto.resultcalculator.LottoRank;

public record LottoResult(
        Map<LottoRank, Integer> rankingCounts,
        double rateOfReturn
) {
}
