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
        checkIsPositive(buyingAmount);
        checkIsSmallerThanMaximumBuyingAmount(buyingAmount);
        checkIsDivisibleByPricePerLotto(buyingAmount);
    }

    public void validateWinningNumber(List<Integer> winningNumber) {
        checkWinningNumberSize(winningNumber);

        for (int i : winningNumber) {
            checkIsPositive(i);
            validateLottoNumberRange(i);
        }
    }

    public void validateBonusNumber(int bonusNumber, List<Integer> winningNumber) {
        checkIsPositive(bonusNumber);
        checkUniquenessOfBonusNumber(bonusNumber, winningNumber);
    }

    private void checkIsPositive(int buyingAmount) {
        if (buyingAmount <= 0) {
            throw new IllegalArgumentException();
        }
    }

    private void checkIsSmallerThanMaximumBuyingAmount(int buyingAmount) {
        if (buyingAmount > MAXIMUM_BUYING_AMOUNT) {
            throw new IllegalArgumentException();
        }
    }

    private void checkIsDivisibleByPricePerLotto(int buyingAmount) {
        if ((buyingAmount % PRICE_PER_LOTTO) != 0) {
            throw new IllegalArgumentException();
        }
    }

    private void checkWinningNumberSize(List<Integer> winningNumber) {
        if (winningNumber.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException();
        }
    }

    private void validateLottoNumberRange(int number) {
        if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException();
        }
    }

    private void checkUniquenessOfBonusNumber(int bonusNumber, List<Integer> winningNumber) {
        Set<Integer> winningNumberSet = new HashSet<>(winningNumber);

        if (winningNumberSet.contains(bonusNumber)) {
            throw new IllegalArgumentException();
        }
    }
}