package irvine.oeis.a053;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A053294 a(0)=1, a(m+1) = Sum_{k=0..m}[a(k)^2 * a(m-k)^2].
 * @author Sean A. Irvine
 */
public class A053294 extends CachedSequence {

  /** Construct the sequence. */
  public A053294() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(a(k).square().multiply(a(n - 1 - k).square()));
    }
    return sum;
  }
}
