package irvine.oeis.a006;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006874 Number of mu-atoms of period n on continent of Mandelbrot set.
 * @author Sean A. Irvine
 */
public class A006874 extends CachedSequence {

  /** Construct the sequence. */
  public A006874() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(a(Functions.GCD.i(n, k)));
    }
    return sum;
  }
}
