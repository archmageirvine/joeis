package irvine.oeis.a039;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.prime.WieferichPrimes;

/**
 * A039951 a(n) is the smallest prime p such that p^2 divides n^(p-1) - 1.
 * @author Sean A. Irvine
 */
public class A039951 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    return leastPrime(mN);
  }

  /**
   * Find the first prime whose square divides the Fermat difference.
   * @param n base
   * @return least such prime
   */
  protected Z leastPrime(final Z n) {
    if (n.signum() > 0 && n.compareTo(64) <= 0) {
      return new WieferichPrimes(n.longValueExact()).next();
    }
    Z p = Z.ONE;
    while (true) {
      p = mPrime.nextPrime(p);
      final Z p2 = p.square();
      if (n.modPow(p.subtract(1), p2).isOne()) {
        return p;
      }
    }
  }
}
