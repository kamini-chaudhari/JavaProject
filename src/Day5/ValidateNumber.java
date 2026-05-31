package Day5;

public class ValidateNumber {

	public static void checkEven(int number) throws OddNumberException {
        if (number % 2 != 0) {
            throw new OddNumberException(
                "you enter odd number please enter even number"
            );
}
  }
	}