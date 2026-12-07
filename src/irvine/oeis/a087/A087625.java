package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087625 Number of primes in the ring Z_n.
 * @author Sean A. Irvine
 */
public class A087625 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long cnt = 0;
    for (long k = 1; k < mN; ++k) {
      final long g = Functions.GCD.l(k, mN);
      if (g != mN && Predicates.PRIME.is(g)) {
        ++cnt;
      }
    }
    return Z.valueOf(cnt);
  }
}

