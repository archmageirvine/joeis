package irvine.oeis.a338;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A338049 a(n) is the smallest prime that is not less than prime(n) and is such that prime(n)*a(n)+2 is semiprime.
 * @author Gregory Morse
 */
public class A338049 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mP = Z.ONE;

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    Z q = mP;
    while (!Predicates.SEMIPRIME.is(mP.multiply(q).add(2))) {
      q = mPrime.nextPrime(q);
    }
    return q;
  }
}
