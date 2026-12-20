package irvine.oeis.a054;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a000.A000027;

/**
 * A054762 a(n) is a cube mod a(i) for all i &lt; n.
 * @author Sean A. Irvine
 */
public class A054762 extends GreedyPairSequence {

  private static boolean isCube(final Z n, final Z t) {
    final long m = t.longValueExact();
    final long r = n.mod(m);
    for (long k = 0; k < m; ++k) {
      if (LongUtils.modPow(k, 3, m) == r) {
        return true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A054762() {
    super(1, new A000027(), (n, t) -> isCube(n, t));
  }
}
