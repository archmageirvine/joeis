package irvine.oeis.a111;

import irvine.oeis.DivisorSumFilter;

/**
 * A111592 Admirable numbers. A number n is admirable if there exists a proper divisor d' of n such that sigma(n)-2d'=2n, where sigma(n) is the sum of all divisors of n.
 * @author Gregory Morse
 */
public class A111592 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A111592() {
    super(Type.ORDINARY, 1);
  }

  /**
   * Return the proper divisor whose sign can be reversed.
   * @param n number to test
   * @param sum divisor sum
   * @return the divisor, or zero if none exists
   */
  protected static long divisor(final long n, final long sum) {
    final long d = sum / 2 - n;
    return (sum & 1) == 0 && d > 0 && d < n && n % d == 0 ? d : 0;
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return divisor(n, sum) != 0;
  }
}
