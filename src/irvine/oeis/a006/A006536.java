package irvine.oeis.a006;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a002.A002854;

/**
 * A006536 Switching classes of digraphs.
 * @author Gregory Morse
 */
public class A006536 extends A002854 {

  /** Construct the sequence. */
  public A006536() {
    super(2); // a(n) counts switching classes on n+1 vertices.
  }

  @Override
  protected Q m(final int[] j) {
    // The switches impose one parity constraint per cycle except one:
    // cycles with least 2-adic valuation share a parity, all others have even parity.
    int exponent = 1;
    for (int k = 1; k < j.length; ++k) {
      exponent += j[k] * (k * j[k] - 2);
      for (int r = 1; r < k; ++r) {
        exponent += 2 * Functions.GCD.i(r, k) * j[r] * j[k];
      }
    }
    return new Q(Z.ONE.shiftLeft(exponent));
  }
}
