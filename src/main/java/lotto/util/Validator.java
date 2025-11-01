package lotto.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validator {

    private static final int MAXIMUM_BUYING_AMOUNT = 100000;
    private static final int PRICE_PER_LOTTO = 1000;
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;

    public void validateBuyingAmount(int buyingAmount) {

        //3. 음수와 0은 허락하지 않음.
        checkIsPositive(buyingAmount);

        //4. 10만원 초과는 허락하지 않음
        if (buyingAmount > MAXIMUM_BUYING_AMOUNT) {
            throw new IllegalArgumentException();
        }

        // 5. 1000원으로 나누어 떨어지지 않으면 안된다.
        if ((buyingAmount % PRICE_PER_LOTTO) != 0) {
            throw new IllegalArgumentException();
        }
    }

    public void validateWinningNumber(List<Integer> winningNumber) {

        if (winningNumber.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException();
        }

        for (int i : winningNumber) {
            checkIsPositive(i);
            validateLottoNumberRange(i);
        }
    }

    private void validateLottoNumberRange(int number) {
        if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException();
        }
    }

    private void checkIsPositive(int buyingAmount) {
        if (buyingAmount <= 0) {
            throw new IllegalArgumentException();
        }
    }

    public void validateBonusNumber(int bonusNumber, List<Integer> winningNumber) {
        checkIsPositive(bonusNumber);
        ensureUniquenessOfBonusNumber(bonusNumber, winningNumber);
    }

    private static void ensureUniquenessOfBonusNumber(int bonusNumber, List<Integer> winningNumber) {
        Set<Integer> winningNumberSet = new HashSet<>(winningNumber);

        if (winningNumberSet.contains(bonusNumber)) {
            throw new IllegalArgumentException();
        }
    }
}