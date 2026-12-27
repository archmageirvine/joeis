package irvine.oeis.a038;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A038364 Numbers n such that n = (product of digits of n) + (sum of digits of n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A038364 extends FiniteSequence {

  /** Construct the sequence. */
  public A038364() {
    super(1, FINITE, new Z[0]);
    // With d >= 4 digits the number minus its digit product is at least
    // 10^(d-1) - 9^(d-1), greater than the maximum digit sum 9d.
    for (int n = 0; n < 1000; ++n) {
      if (Functions.DIGIT_SUM.i(n) + Functions.DIGIT_PRODUCT.i(n) == n) {
        add(Z.valueOf(n));
      }
    }
  }
}
