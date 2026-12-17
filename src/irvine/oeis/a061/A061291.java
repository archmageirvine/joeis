package irvine.oeis.a061;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A061291 a(1) = 1; a(n+1) = a(1) + a(2)*(a(2) + a(3)*(a(3) +...+a(n-1)*(a(n-1) + a(n))...)).
 * @author Sean A. Irvine
 */
public class A061291 extends CachedSequence {

  /** Construct the sequence. */
  public A061291() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    Z t = a(n);
    for (int k = n - 2; k >= 0; --k) {
      t = t.add(a(k + 1)).multiply(a(k + 1));
    }
    return t;
  }
}
