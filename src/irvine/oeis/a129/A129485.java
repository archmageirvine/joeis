package irvine.oeis.a129;

import irvine.oeis.DivisorSumFilter;

/**
 * A129485 Odd unitary abundant numbers.
 * @author Gregory Morse
 */
public class A129485 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A129485() {
    super(Type.UNITARY, 2);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n;
  }
}
