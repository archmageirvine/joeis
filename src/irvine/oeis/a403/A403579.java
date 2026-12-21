package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403579 allocated for Rubens Vilhena Fonseca.
 * @author Sean A. Irvine
 */
public class A403579 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private int mN = 0;

  /*
   * Computes T(x): the number of distinct even sums u + v
   * where u and v are distinct primes with x/2 &lt; u &lt; v &lt;= x.
   */
  private int t(final long x) {
    final List<Long> primes = new ArrayList<>();
    long p = mPrime.nextPrime(x / 2);
    while (p <= x) {
      primes.add(p);
      p = mPrime.nextPrime(p);
    }
    final HashSet<Long> sums = new HashSet<>();
    final int size = primes.size();
    for (int i = 0; i < size; ++i) {
      final long u = primes.get(i);
      for (int j = i + 1; j < size; ++j) {
        final long s = u + primes.get(j);
        if ((s & 1L) == 0) {
          sums.add(s);
        }
      }
    }
    return sums.size();
  }

  @Override
  public Z next() {
    ++mN;
    final long limit = Functions.PRIME.l(3 * ((mN + 4) / 2)) - 1;
    for (long x = limit; x >= 1; --x) {
      if (t(x) < mN) {
        return Z.valueOf(x + 1);
      }
    }
    return Z.ONE;
  }
}
