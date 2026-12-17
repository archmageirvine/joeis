package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A117565 Numbers n such that n is 7*(the sum of decimal digits squared of n).
 * @author Georg Fischer
 */
public class A117565 extends FiniteSequence {

  /** Construct the sequence. */
  public A117565() {
    super(1, FINITE, new Z[0]);
    // For d >= 5, 7 * 81d < 10^(d-1).
    for (int n = 0; n <= 7 * 81 * 4; n += 7) {
      if (7 * Functions.DIGIT_SUM_SQUARES.i(n) == n) {
        add(Z.valueOf(n));
      }
    }
  }
}
