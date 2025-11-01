package lotto.util;

public class Validator {

    public int validateBuyingAmount(int buyingAmount) {

        //3. 음수와 0은 허락하지 않음.
        if (buyingAmount <= 0) {
            throw new IllegalArgumentException();
        }

        //4. 10만원 초과는 허락하지 않음
        if (buyingAmount > 100000) {
            throw new IllegalArgumentException();
        }

        // 5. 1000원으로 나누어 떨어지지 않으면 안된다.
        if ((buyingAmount % 1000) != 0) {
            throw new IllegalArgumentException();
        }

        return buyingAmount;
    }
}