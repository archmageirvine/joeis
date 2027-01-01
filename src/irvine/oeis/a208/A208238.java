package irvine.oeis.a208;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A208238 Smallest prime greater than n, containing it in binary representation.
 * @author Gregory Morse
 */
public class A208238 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private long mN = -1;

  @Override
  public Z next() {
    final String pattern = Long.toBinaryString(++mN);
    long p = mN;
    do {
      p = mPrime.nextPrime(p);
    } while (!Long.toBinaryString(p).contains(pattern));
    return Z.valueOf(p);
  }
}
