package irvine.oeis.a023;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A023361 Number of compositions of n into positive triangular numbers.
 * @author Sean A. Irvine
 */
public class A023361 extends CachedSequence {

  /** Construct the sequence. */
  public A023361() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int t, k = 1; (t = Functions.TRIANGULAR.i(k)) <= n; ++k) {
      sum = sum.add(a(n - t));
    }
    return sum;
  }
}
