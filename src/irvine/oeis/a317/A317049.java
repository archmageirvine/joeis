package irvine.oeis.a317;

import irvine.oeis.DivisorSumFilter;

/**
 * A317049 Numbers k such that both k and k + 3 are consecutive deficient numbers.
 * @author Gregory Morse
 */
public class A317049 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A317049() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    if (!(sum < 2 * n && sigma(3) < 2 * (n + 3))) {
      return false;
    }
    for (int i = 1; i < 3; ++i) {
      if (sigma(i) < 2 * (n + i)) {
        return false;
      }
    }
    return true;
  }
}
