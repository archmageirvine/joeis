package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A115518 Numbers n such that the sum of the digits of n times the sum of the digits squared of n equals n.
 * @author Georg Fischer
 */
public class A115518 extends FiniteSequence {

  /** Construct the sequence. */
  public A115518() {
    super(1, FINITE, new Z[0]);
    // For d >= 6, (9d)(81d) < 10^(d-1).
    for (int n = 1; n <= 45 * 405; ++n) {
      if (Functions.DIGIT_SUM.i(n) * Functions.DIGIT_SUM_SQUARES.i(n) == n) {
        add(Z.valueOf(n));
      }
    }
  }
}
