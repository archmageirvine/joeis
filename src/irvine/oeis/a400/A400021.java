package irvine.oeis.a400;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400021 a(n) is the number of grid points in an n X n X n cube that cannot be connected by two straight lines to given pair of opposite corners without passing through another grid point.
 * @author Sean A. Irvine
 */
public class A400021 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long cnt = 0;
    for (long x = 0; x <= mN; ++x) {
      for (long y = 0; y <= mN; ++y) {
        final long g = Functions.GCD.l(x, y);
        if (g != 1) {
          final long h = Functions.GCD.l(mN - x, mN - y);
          if (h != 1) {
            for (long z = 0; z <= mN; ++z) {
              if (Functions.GCD.l(g, z) > 1 && Functions.GCD.l(h, mN - z) > 1) {
                ++cnt;
              }
            }
          }
        }
      }
    }
    return Z.valueOf(cnt);
  }
}
