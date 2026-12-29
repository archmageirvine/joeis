package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088019 Number of twin primes between n and 2n (inclusive).
 * @author Sean A. Irvine
 */
public class A088019 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final long m = 2 * ++mN;
    long cnt = 0;
    for (long p = Functions.NEXT_PRIME.l(mN - 1); p <= m; p = Functions.NEXT_PRIME.l(p)) {
      if (Predicates.PRIME.is(p - 2) || Predicates.PRIME.is(p + 2)) {
        ++cnt;
      }
    }
    return Z.valueOf(cnt);
  }
}
