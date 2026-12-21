package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A087795 Minimal last term of an n-tuple of pairwise coprime composites in an arithmetic progression.
 * @author Sean A. Irvine
 */
public class A087795 extends Sequence3 {

  private long mN = 2;
  private long mM = 1;

  static boolean is(final long m, final long n, final long d) {
    for (long k = 1; k < n; ++k) {
      if (Predicates.PRIME.is(m - k * d)) {
        return false;
      }
    }
    for (long k = 1; k < n; ++k) {
      final long v = m - k * d;
      for (long j = 0; j < k; ++j) {
        if (Functions.GCD.l(v, m - j * d) > 1) {
          return false;
        }
      }
    }
    return true;
  }

  private boolean is(final long m, final long n) {
    if (Predicates.PRIME.is(m)) {
      return false;
    }
    for (long d = 1; d * n < m; ++d) {
      if (is(m, n, d)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    ++mN;
    while (!is(mM, mN)) {
      ++mM;
    }
    return Z.valueOf(mM);
  }
}

