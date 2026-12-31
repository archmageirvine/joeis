package irvine.oeis.a088;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088047 Smallest prime(k) such that prime(k) - prime(j) == 0 (mod prime(n)), for some j &lt; k.
 * @author Sean A. Irvine
 */
public class A088047 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mP = 1;

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    final long s = mPrime.nextPrime(mP);
    long q = mP;
    while (true) {
      q = mPrime.nextPrime(q);
      for (long r = 2; r < q; r = mPrime.nextPrime(r)) {
        if ((q - r) % mP == 0) {
          return Z.valueOf(q);
        }
      }
    }
  }
}
