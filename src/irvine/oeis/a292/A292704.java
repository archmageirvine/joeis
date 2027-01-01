package irvine.oeis.a292;

import irvine.oeis.DivisorSumFilter;

/**
 * A292704 Unitary abundant numbers k such that k+2 is also unitary abundant.
 * @author Gregory Morse
 */
public class A292704 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A292704() {
    super(Type.UNITARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && sigma(2) > 2 * (n + 2);
  }
}
