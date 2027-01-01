package irvine.oeis.a214;

import irvine.oeis.DivisorSumFilter;

/**
 * A214408 Abundant numbers for which the abundance is not a divisor.
 * @author Gregory Morse
 */
public class A214408 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A214408() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && n % (sum - 2 * n) != 0;
  }
}
