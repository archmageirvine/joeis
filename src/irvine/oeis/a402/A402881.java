package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402881 a(n) is the number of grid points in an n X n X n cube that cannot be directly connected by straight lines to all 8 corners of the cube.
 * @author Sean A. Irvine
 */
public class A402881 extends Sequence1 {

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
              if (Functions.GCD.l(g, z) > 1
                && Functions.GCD.l(h, z) > 1
                && Functions.GCD.l(mN - x, y, z) > 1
                && Functions.GCD.l(x, mN - y, z) > 1
                && Functions.GCD.l(g, mN - z) > 1
                && Functions.GCD.l(h, mN - z) > 1
                && Functions.GCD.l(mN - x, y, mN - z) > 1
                && Functions.GCD.l(x, mN - y, mN - z) > 1
              ) {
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

