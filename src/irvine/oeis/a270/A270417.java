package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A270417 Number of integer-sided right triangles with semiperimeter n.
 * @author Gregory Morse
 */
public class A270417 extends Sequence1 {

  private int mN = 0;
  private long[] mCounts = new long[1];

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = new long[Math.multiplyExact(2, mN)];
      // Primitive semiperimeters are u(u+v) by Euclid's parametrization.
      for (long u = 2; u * u < mCounts.length; ++u) {
        for (long v = 1 + (u & 1); v < u; v += 2) {
          if (Functions.GCD.l(u, v) == 1) {
            final long s = u * (u + v);
            for (long k = s; k < mCounts.length; k += s) {
              ++mCounts[(int) k];
            }
          }
        }
      }
    }
    return Z.valueOf(mCounts[mN]);
  }
}
