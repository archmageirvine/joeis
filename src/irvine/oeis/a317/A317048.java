package irvine.oeis.a317;

import irvine.oeis.DivisorSumFilter;

/**
 * A317048 Numbers k such that both k and k + 2 are consecutive deficient numbers.
 * @author Gregory Morse
 */
public class A317048 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A317048() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    if (!(sum < 2 * n && sigma(2) < 2 * (n + 2))) {
      return false;
    }
    for (int i = 1; i < 2; ++i) {
      if (sigma(i) < 2 * (n + i)) {
        return false;
      }
    }
    return true;
  }
}
