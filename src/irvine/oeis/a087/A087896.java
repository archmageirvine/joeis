package irvine.oeis.a087;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A087896 Least prime p such that n^p - (n-1)^p is composite.
 * @author Sean A. Irvine
 */
public class A087896 extends Sequence2 {

  private final Fast mPrime = new Fast();
  private long mN = 1;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    final Z n1 = Z.valueOf(mN - 1);
    long p = 1;
    while (true) {
      p = mPrime.nextPrime(p);
      if (Predicates.COMPOSITE.is(n.pow(p).subtract(n1.pow(p)))) {
        return Z.valueOf(p);
      }
    }
  }
}
