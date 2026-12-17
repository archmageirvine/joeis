package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A092596 Natural numbers n for which sum of decimal digits is greater than n/2.
 * @author Georg Fischer
 */
public class A092596 extends FiniteSequence {

  /** Construct the sequence. */
  public A092596() {
    super(1, FINITE, new Z[0]);
    // For d >= 3, 18d < 10^(d-1).
    for (int n = 1; n <= 36; ++n) {
      if (2 * Functions.DIGIT_SUM.i(n) > n) {
        add(Z.valueOf(n));
      }
    }
  }
}
