package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A092598 Natural numbers n for which sum of decimal digits is greater than n/4.
 * @author Georg Fischer
 */
public class A092598 extends FiniteSequence {

  /** Construct the sequence. */
  public A092598() {
    super(1, FINITE, new Z[0]);
    // For d >= 3, 36d < 10^(d-1).
    for (int n = 1; n <= 72; ++n) {
      if (4 * Functions.DIGIT_SUM.i(n) > n) {
        add(Z.valueOf(n));
      }
    }
  }
}
