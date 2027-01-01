package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A101337 Sum of (each digit of n raised to the power (number of digits in n)).
 * @author Gregory Morse
 */
public class A101337 extends LambdaSequence {

  /** Construct the sequence. */
  public A101337() {
    super(1, n -> {
      final int len = Functions.DIGIT_LENGTH.i(n);
      Z sum = Z.ZERO;
      for (long m = n; m > 0; m /= 10) {
        sum = sum.add(Z.valueOf(m % 10).pow(len));
      }
      return sum;
    });
  }
}
