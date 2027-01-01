package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358351 Number of values of m such that m + (sum of digits of m) + (product of digits of m) is n.
 * @author Gregory Morse
 */
public class A358351 extends LambdaSequence {

  /** Construct the sequence. */
  public A358351() {
    super(1, n -> {
      long count = 0;
      for (long m = 1; m < n; ++m) {
        if (Functions.DIGIT_SUM.l(m) + Functions.DIGIT_PRODUCT.l(m) == n - m) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
