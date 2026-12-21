package irvine.oeis.a248;

import irvine.factor.util.SegmentedMultiplicativeSieve;

/**
 * A248588 Least positive integer m such that m + n divides sigma(m), where sigma(m) is the sum of all positive divisors of m.
 * @author Gregory Morse
 */
public class A248588 extends A248035 {

  /** Construct the sequence. */
  public A248588() {
    super(SegmentedMultiplicativeSieve.sigma(BLOCK));
  }

  @Override
  protected boolean accept(final long x, final long y, final long modulus) {
    return x % modulus == 0;
  }
}
