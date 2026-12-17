package irvine.oeis.a087;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A087796 Corresponding common difference associated with A087795.
 * @author Sean A. Irvine
 */
public class A087796 extends Sequence3 {

  private long mN = 2;
  private long mM = 1;

  private long is(final long m, final long n) {
    if (Predicates.PRIME.is(m)) {
      return 0;
    }
    for (long d = 1; d * n < m; ++d) {
      if (A087795.is(m, n, d)) {
        return d;
      }
    }
    return 0;
  }

  @Override
  public Z next() {
    ++mN;
    while (true) {
      final long d = is(mM, mN);
      if (d > 0) {
        return Z.valueOf(d);
      }
      ++mM;
    }
  }
}

