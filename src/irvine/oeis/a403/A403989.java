package irvine.oeis.a403;

import irvine.factor.prime.Fast;

/**
 * A403989 Number of integer partitions of n in which the sum of each part and its multiplicity is a prime number.
 * @author Gregory Morse
 */
public class A403989 extends A403988 {

  private final Fast mPrime = new Fast();

  @Override
  protected boolean accept(final int part, final int copies) {
    return mPrime.isPrime((long) part + copies);
  }
}
