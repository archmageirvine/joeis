package irvine.oeis.a248;

import irvine.factor.util.SegmentedMultiplicativeSieve;

/**
 * A248036 Least positive integer m such that m + n divides sigma(m)^2 + sigma(n)^2, where sigma(k) denotes the number of positive divisors of k.
 * @author Gregory Morse
 */
public class A248036 extends A248035 {

  /** Construct the sequence. */
  public A248036() {
    super(SegmentedMultiplicativeSieve.sigma(BLOCK));
  }
}
