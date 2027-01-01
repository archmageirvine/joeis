package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403725 Triangle read by rows: T(n,k) is the smallest number of unit line segments needed to break all rectangles in an n X k rectangular grid of unit cells.
 * @author Sean A. Irvine
 */
public class A403725 extends Sequence1 {

  private long mN = 1;
  private long mM = 0;

  private long e(final long n, final long k) {
    return ((n * k) % 3 == 1 ? 1 : 0) * ((Functions.GCD.l(n, k) & 1) == 1 ? 1 : 0);
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    switch ((int) mM) {
      case 1:
        return Z.valueOf(mN);
      case 2:
        return Z.valueOf((3 * mN + 1) / 2);
      case 3:
        return Z.valueOf(2 * mN + 1);
      case 4:
        return Z.valueOf((30 * mN + 10) / 11);
      default:
        return Z.valueOf(2 * mN).multiply(mM).divide(3).add(1 + e(mN, mM));
    }
  }
}
