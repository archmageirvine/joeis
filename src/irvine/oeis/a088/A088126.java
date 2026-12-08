package irvine.oeis.a088;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Conjectural;
import irvine.oeis.Sequence1;

/**
 * A347021 Let f(n, x) = x+3x^2+6x^3+...+(n(n+1)/2)x^n; then a(n) = least x such that f(n, x) is a triangular number, or 0 if no such x exists.
 * @author Sean A. Irvine
 */
public class A088126 extends Sequence1 implements Conjectural {

  private static final long LIMIT = 1000000;
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    for (long x = 1; x <= LIMIT; ++x) {
      Z s = Z.ZERO;
      Z xk = Z.ONE;
      for (long k = 1; k <= mN; ++k) {
        xk = xk.multiply(x);
        s = s.add(xk.multiply(k * (k + 1) / 2));
      }
      if (Predicates.TRIANGULAR.is(s)) {
        return Z.valueOf(x);
      }
    }
    return Z.ZERO; // assume no solution
  }
}
