package irvine.oeis.a058;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A058315 Apply inverse of "INVERT" transform to primes with prime exponents.
 * @author Sean A. Irvine
 */
public class A058315 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private final List<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size();
    Z t = n == 0 ? Z.ONE : Z.ZERO;
    for (long p = 2; p <= n; p = mPrime.nextPrime(p)) {
      t = t.subtract(mTerms.get(n - (int) p).multiply(p));
    }
    mTerms.add(t);
    return t;
  }
}
