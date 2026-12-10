package irvine.oeis.a402;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a068.A068522;

/**
 * A402612 a(n) is the smallest prime p such that iteration of A068522 starting at p yields exactly n distinct prime terms, including p itself, followed by a composite term.
 * @author Sean A. Irvine
 */
public class A402612 extends Sequence1 {

  private final DirectSequence mA = new A068522();
  private final Fast mPrime = new Fast();
  private int mN = 0;

  private boolean is(final long p, final int n) {
    long q = p;
    for (int k = 1; k < n; ++k) {
      q = mA.a(q).longValueExact();
      if (!mPrime.isPrime(q)) {
        return false;
      }
    }
    return Predicates.COMPOSITE.is(mA.a(q));
  }

  @Override
  public Z next() {
    ++mN;
    long p = 2;
    while (!is(p, mN)) {
      p = mPrime.nextPrime(p);
    }
    return Z.valueOf(p);
  }
}
