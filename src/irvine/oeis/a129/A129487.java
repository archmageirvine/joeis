package irvine.oeis.a129;

import irvine.oeis.DivisorSumFilter;

/**
 * A129487 Unitary deficient numbers.
 * @author Gregory Morse
 */
public class A129487 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A129487() {
    super(Type.UNITARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum < 2 * n;
  }
}
