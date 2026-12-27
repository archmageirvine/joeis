package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A319809 Numbers k that are equal to 2*k when expressed in base 9 and then interpreted in base 10.
 * @author Georg Fischer, Gregory Morse
 */
public class A319809 extends FiniteSequence {

  /** Construct the sequence. */
  public A319809() {
    super(1, FINITE, new Z[0]);
    // In sum d_i*(10^i - 2*9^i) = 0, the negative contributions
    // (i <= 6) total at most 677048 in magnitude, and 10^7 - 2*9^7
    // is 434062. Thus the leading base-9 digit is 1 at position 7.
    final int start = 9 * 9 * 9 * 9 * 9 * 9 * 9;
    for (int n = start; n < 2 * start; ++n) {
      int t = n;
      int m = 2 * n;
      while (t > 0 && t % 9 == m % 10) {
        t /= 9;
        m /= 10;
      }
      if (t == 0 && m == 0) {
        add(Z.valueOf(n));
      }
    }
  }
}
