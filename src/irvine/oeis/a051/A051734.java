package irvine.oeis.a051;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A051734 a(n) = Sum_{i=0..n-1} (-1)^i * min(i+1,n-i) * a(i), a(0)=1.
 * @author Sean A. Irvine
 */
public class A051734 extends CachedSequence {

  /** Construct the sequence. */
  public A051734() {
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
      sum = sum.signedAdd((k & 1) == 0, a(k).multiply(Math.min(k + 1, n - k)));
    }
    return sum;
  }
}
