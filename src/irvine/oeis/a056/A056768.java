package irvine.oeis.a056;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.a000.A000607;

/**
 * A056768 Number of partitions of the n-th prime into parts that are all primes.
 * @author Sean A. Irvine
 */
public class A056768 extends A000607 {

  private final Fast mPrime = new Fast();
  private long mP = 1;

  /** Construct the sequence. */
  public A056768() {
    setOffset(1);
  }

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    return mS.coeff(mP);
  }
}
