package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403505 Numbers k such that k^2 = u^2 + b^3 for some integers u &gt;= 0 and b &gt;= 1.
 * @author Sean A. Irvine
 */
public class A403505 extends Sequence1 {

  private long mN = -1;

  @Override
  public Z next() {
    if (mN == -1) {
      mN = 0;
      return Z.ZERO;
    }
    while (true) {
      final Z n2 = Z.valueOf(++mN).square();
      long x = 0;
      while (true) {
        final Z x3 = Z.valueOf(++x).pow(3);
        final Z w2 = n2.subtract(x3);
        if (w2.signum() < 0) {
          break;
        }
        if (Predicates.SQUARE.is(w2)) {
          return Z.valueOf(mN);
        }
      }
    }
  }
}
