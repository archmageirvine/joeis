package irvine.oeis.a028;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A028722 Square classes of 2-adic rationals.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A028722 extends FiniteSequence {

  /** Construct the sequence. */
  public A028722() {
    super(0, FINITE, Z.ZERO);
    // Take valuation 0 or 1 and one odd unit representative modulo 8.
    for (int n = 1; n < 16; ++n) {
      if (((n & 1) == 1 && n < 8) || (n & 3) == 2) {
        add(Z.valueOf(n));
      }
    }
  }
}
