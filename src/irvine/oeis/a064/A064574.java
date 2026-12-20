package irvine.oeis.a064;

import irvine.factor.prime.Fast;

/**
 * A064574 Number of partitions of n into parts which are all powers of the same composite.
 * @author Sean A. Irvine
 */
public class A064574 extends A064572 {

  private final Fast mPrime = new Fast();

  @Override
  protected boolean include(final int k) {
    return !mPrime.isPrime(k);
  }
}
