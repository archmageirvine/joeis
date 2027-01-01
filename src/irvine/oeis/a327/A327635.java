package irvine.oeis.a327;

import irvine.oeis.DivisorSumFilter;

/**
 * A327635 Numbers k such that both k and k+1 are infinitary abundant numbers (A129656).
 * @author Gregory Morse
 */
public class A327635 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A327635() {
    super(Type.INFINITARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && sigma(1) > 2 * (n + 1);
  }
}
