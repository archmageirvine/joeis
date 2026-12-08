package irvine.oeis.a087;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Conjectural;
import irvine.oeis.Sequence1;

/**
 * A087702 Triangular numbers arising in A088126.
 * @author Sean A. Irvine
 */
public class A087702 extends Sequence1 implements Conjectural {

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
        return s;
      }
    }
    return Z.ZERO; // assume no solution
  }
}
