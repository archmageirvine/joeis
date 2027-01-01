package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A178464 Minimal number of unit line segments that must be removed from an n X n square array of cells in order to break all rectangles.
 * @author Sean A. Irvine
 */
public class A178464 extends Sequence1 {

  // Cf. A403725

  private static final long[] SMALL = {1, 3, 7, 11};
  private long mN = 0;

  private long e(final long n) {
    return ((n * n) % 3 == 1 ? 1 : 0) * ((n & 1) == 1 ? 1 : 0);
  }

  @Override
  public Z next() {
    if (++mN <= SMALL.length) {
      return Z.valueOf(SMALL[(int) (mN - 1)]);
    }
    return Z.valueOf(2 * mN).multiply(mN).divide(3).add(1 + e(mN));
  }
}
