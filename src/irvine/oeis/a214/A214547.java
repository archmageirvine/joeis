package irvine.oeis.a214;

import irvine.oeis.DivisorSumFilter;

/**
 * A214547 Deficient numbers for which the (absolute value of) abundance is not a divisor.
 * @author Gregory Morse
 */
public class A214547 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A214547() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum < 2 * n && n % (2 * n - sum) != 0;
  }
}
