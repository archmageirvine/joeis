package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A268124 a(n) = n^4 * (n+3)^6 * 4^(-n).
 * @author Georg Fischer, Gregory Morse
 */
public class A268124 extends FiniteSequence {

  /** Construct the sequence. */
  public A268124() {
    super(0, FINITE, new Z[0]);
    add(Z.ZERO);
    // For n >= 13, v_2 of the numerator is at most 6 log_2(n+3) < 2n.
    for (int n = 1; n <= 12; ++n) {
      final Z t = Z.valueOf(n).pow(4).multiply(Z.valueOf(n + 3).pow(6));
      if (t.getLowestSetBit() >= 2 * n) {
        add(t.shiftRight(2L * n));
      }
    }
  }
}
