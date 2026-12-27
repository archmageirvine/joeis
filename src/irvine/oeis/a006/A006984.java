package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A006984 Greatest minimal norm of sublattice of index n in hexagonal lattice.
 * @author Gregory Morse
 */
public class A006984 extends Sequence1 {

  private long mN = 0;

  // Gauss reduction in Gram coordinates u = |x|^2, v = |y|^2, w = 2(x.y).
  private long minimum(long u, long v, long w) {
    while (true) {
      if (u > v) {
        final long t = u;
        u = v;
        v = t;
      }
      w = Math.abs(w);
      if (w <= u) {
        return u;
      }
      final long q = (w + u) / (2 * u);
      v -= q * (w - q * u);
      w -= 2 * q * u;
    }
  }

  @Override
  public Z next() {
    ++mN;
    long best = 0;
    // Hermite bases (a,0), (r,b) in the hexagonal basis with angle Pi/3.
    for (long a = 1; a <= mN; ++a) {
      if (mN % a == 0) {
        final long b = mN / a;
        for (long r = 0; r < a; ++r) {
          best = Math.max(best, minimum(a * a, r * r + r * b + b * b, a * (2 * r + b)));
          if (best == mN) {
            return Z.valueOf(best);
          }
        }
      }
    }
    return Z.valueOf(best);
  }
}
