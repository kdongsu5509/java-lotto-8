package lotto.issuer;

import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;

public class LottoAutomaticIssuer implements LottoIssuer {
    @Override
    public List<Lotto> issue(int money) {
        List<Lotto> issuedLottos = new ArrayList<>();
        int lottoAmount = money / 1000;

        for (int i = 0; i < lottoAmount; i++) {
            List<Integer> temp = List.of(1, 2, 3, 4, 5, 6);
            issuedLottos.add(new Lotto(temp));
        }
        return issuedLottos;
    }
}
