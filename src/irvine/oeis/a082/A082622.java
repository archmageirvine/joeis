package irvine.oeis.a082;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A082622 a(1) = 3, a(n) = smallest palindromic prime obtained by inserting two paired digits anywhere in a(n-1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A082622 extends FiniteSequence {

  private static Z extend(final String s) {
    Z best = null;
    for (int k = 0; k <= s.length() / 2; ++k) {
      final int j = s.length() - k;
      for (int d = k == 0 ? 1 : 0; d < 10; ++d) {
        final Z t = new Z(s.substring(0, k) + d + s.substring(k, j) + d + s.substring(j));
        if ((best == null || t.compareTo(best) < 0) && t.isProbablePrime()) {
          best = t;
          break;
        }
      }
    }
    return best;
  }

  /** Construct the sequence. */
  public A082622() {
    super(1, FINITE, new Z[0]);
    for (Z n = Z.THREE; n != null; n = extend(n.toString())) {
      add(n);
    }
  }
}
