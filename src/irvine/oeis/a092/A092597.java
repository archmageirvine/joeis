package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A092597 Natural numbers m whose sum of decimal digits is not smaller than m/3.
 * @author Georg Fischer
 */
public class A092597 extends FiniteSequence {

  /** Construct the sequence. */
  public A092597() {
    super(1, FINITE, new Z[0]);
    // For d >= 3, 27d < 10^(d-1).
    for (int n = 1; n <= 54; ++n) {
      if (3 * Functions.DIGIT_SUM.i(n) >= n) {
        add(Z.valueOf(n));
      }
    }
  }
}
