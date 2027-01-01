package irvine.oeis.a316;

import irvine.oeis.DivisorSumFilter;

/**
 * A316099 Abundant numbers that differ from the next abundant number by 6.
 * @author Gregory Morse
 */
public class A316099 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A316099() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    if (!(sum > 2 * n && sigma(6) > 2 * (n + 6))) {
      return false;
    }
    for (int i = 1; i < 6; ++i) {
      if (sigma(i) > 2 * (n + i)) {
        return false;
      }
    }
    return true;
  }
}
