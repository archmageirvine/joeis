package irvine.oeis.a217;

import irvine.oeis.PrimeDigitMultiplicitySequence;

/**
 * A217419 Numbers factoring 3^r*11^s whose decimal representations are such that each of the digits 0-9 appears a prime number of times.
 * @author Georg Fischer
 */
public class A217419 extends PrimeDigitMultiplicitySequence {

  /** Construct the sequence. */
  public A217419() {
    super(3, 11);
  }
}
