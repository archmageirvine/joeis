package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403422 Number of (1,2)-efficient sets in the n X n grid graph up to grid automorphisms.
 * @author Sean A. Irvine
 */
public class A403422 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final long r = ++mN & 3;
    if (r == 1 || r == 2) {
      return Z.ONE;
    }
    if (r == 3) {
      return Z.ZERO;
    }
    if (mN == 4) {
      return Z.TWO;
    }
    final long k = mN / 4;
    return Z.ONE.shiftLeft(k - 2).add(Z.ONE.shiftLeft(k / 2 - 1)).add(2);
  }
}
