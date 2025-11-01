package lotto.ui;

import java.util.List;

public abstract class AbstractInputRetryTemplate<T> {

    public final T executeWithRetry(String userInput) {
        while (true) {
            try {
                return doExecute(userInput);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public final T executeWithRetry(String userInput, List<Integer> numbers) {
        while (true) {
            try {
                return doExecute(userInput, numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    protected abstract T doExecute(String userInput) throws IllegalArgumentException;

    protected abstract T doExecute(String userInput, List<Integer> numbers) throws IllegalArgumentException;
}