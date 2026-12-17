package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A117810 Numbers m such that m is k*(the sum of decimal digits squared of m), k=153 case.
 * @author Georg Fischer
 */
public class A117810 extends FiniteSequence {

  /** Construct the sequence. */
  public A117810() {
    super(1, FINITE, new Z[0]);
    // For d >= 6, 153 * 81d < 10^(d-1).
    for (int n = 0; n <= 153 * 81 * 5; n += 153) {
      if (153 * Functions.DIGIT_SUM_SQUARES.i(n) == n) {
        add(Z.valueOf(n));
      }
    }
  }
}
