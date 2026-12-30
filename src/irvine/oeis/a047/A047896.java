package irvine.oeis.a047;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A047896 For given n, consider all 4-tuples P = (a,b,c,d) with P.P = n; let d = squared distance to the line OP from the closest point of Z^n (excluding the endpoints); sequence gives max_P d*n.
 * @author Gregory Morse
 */
public class A047896 extends Sequence1 {

  private int mN = 0;

  private long distance(final long... p) {
    // At a closest lattice point q the projection parameter is (p.q)/n.
    // Reflect in the midpoint to restrict it to the first half. If the
    // nearest point is the origin, the next closest is a coordinate unit.
    long best = mN == 1 ? 1 : mN - p[3] * p[3];
    for (long k = 1; k <= mN / 2 && best > 0; ++k) {
      long dot = 0;
      long norm = 0;
      for (final long x : p) {
        final long y = (k * x + mN / 2) / mN;
        dot += x * y;
        norm += y * y;
      }
      if (norm != 0 && dot != mN) {
        best = Math.min(best, mN * norm - dot * dot);
      }
    }
    return best;
  }

  @Override
  public Z next() {
    ++mN;
    long best = 0;
    for (long a = 0; 4 * a * a <= mN; ++a) {
      final long r = mN - a * a;
      for (long b = a; 3 * b * b <= r; ++b) {
        final long s = r - b * b;
        for (long c = b; 2 * c * c <= s; ++c) {
          final long t = s - c * c;
          final long d = Functions.SQRT.l(t);
          if (d * d == t) {
            best = Math.max(best, distance(a, b, c, d));
          }
        }
      }
    }
    return Z.valueOf(best);
  }
}
