package irvine.oeis.a015;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A015487 a(0)=1, a(1)=3, a(n) = sum_{k=0}^{k=n-1} 3^k a(k).
 * @author Sean A. Irvine
 */
public class A015487 extends CachedSequence {

  protected int q() {
    return 3;
  }

  /** Construct the sequence. */
  public A015487() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 2) {
      return n == 0 ? Z.ONE : Z.valueOf(q());
    }
    Z sum = Z.ZERO;
    Z t = Z.ONE;
    for (int k = 0; k < n; ++k, t = t.multiply(q())) {
      sum = sum.add(a(k).multiply(t));
    }
    return sum;
  }
}
