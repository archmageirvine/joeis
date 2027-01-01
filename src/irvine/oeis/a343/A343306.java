package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.DivisorSumFilter;

/**
 * A343306 Numbers k such that there is only 1 abundant number (A005101) among 6*k+1 through 6*k+5.
 * @author Gregory Morse
 */
public class A343306 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A343306() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    if (n % 6 != 0) {
      return false;
    }
    int count = 0;
    for (int k = 1; k < 6; ++k) {
      if (sigma(k) > 2 * (n + k)) {
        ++count;
      }
    }
    return count == 1;
  }

  @Override
  public Z next() {
    return super.next().divide(6);
  }
}
