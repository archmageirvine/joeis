package irvine.oeis.a007;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;

/**
 * A007470 Shifts left when Stirling2 transform is applied twice.
 * @author Sean A. Irvine
 */
public class A007470 extends CachedSequence {

  /** Construct the sequence. */
  public A007470() {
    super(1);
  }

  private final DirectSequence mInner = new CachedSequence(1, Integer.class, n -> {
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(Functions.STIRLING2.z(n, k).multiply(a(k)));
    }
    return sum;
  });

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n <= 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(Functions.STIRLING2.z(n, k).multiply(mInner.a(k)));
    }
    return sum;
  }
}
