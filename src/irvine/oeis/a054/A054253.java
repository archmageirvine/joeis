package irvine.oeis.a054;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A054253 a(n) = n + max{ a(i)*a(n-i) ; 1 &lt;= i &lt;= n-1 }, a(n) = n for n &lt;= 2.
 * @author Sean A. Irvine
 */
public class A054253 extends CachedSequence {

  /** Construct the sequence. */
  public A054253() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.valueOf(n);
    }
    Z max = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      max = max.max(a(k).multiply(a(n - k)));
    }
    return max.add(n);
  }
}
