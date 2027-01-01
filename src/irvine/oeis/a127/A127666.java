package irvine.oeis.a127;

import irvine.oeis.DivisorSumFilter;

/**
 * A127666 Odd infinitary abundant numbers.
 * @author Gregory Morse
 */
public class A127666 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A127666() {
    super(Type.INFINITARY, 2);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n;
  }
}
