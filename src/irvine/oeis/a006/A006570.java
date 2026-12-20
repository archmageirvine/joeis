package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006570 From trees with valency &lt;= 3.
 * @author Sean A. Irvine
 */
public class A006570 extends CachedSequence {

  /** Construct the sequence. */
  public A006570() {
    super(1);
  }

  private Z pairs(final int n) {
    Z sum = (n & 1) == 0 ? a(n / 2) : Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(a(k).multiply(a(n - k)));
    }
    return sum.divide2();
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 1 ? Z.ONE : a(n - 1).add(pairs(n)).add(pairs(n - 1));
  }
}
