package irvine.oeis.a007;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007469 Shifts left 2 places under Stirling2 transform.
 * @author Sean A. Irvine
 */
public class A007469 extends CachedSequence {

  /** Construct the sequence. */
  public A007469() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 2;
    if (n <= 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(Functions.STIRLING2.z(n, k).multiply(a(k)));
    }
    return sum;
  }
}
