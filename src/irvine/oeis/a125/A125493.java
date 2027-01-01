package irvine.oeis.a125;

import irvine.oeis.DivisorSumFilter;

/**
 * A125493 Composite deficient numbers.
 * @author Gregory Morse
 */
public class A125493 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A125493() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum < 2 * n && sum > n + 1;
  }
}
