package irvine.oeis.a005;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005121 Number of ultradissimilarity relations on an n-set.
 * @author Sean A. Irvine
 */
public class A005121 extends CachedSequence {

  /** Construct the sequence. */
  public A005121() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z s = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      s = s.add(Functions.STIRLING2.z(n, k).multiply(a(k)));
    }
    return s;
  }
}
