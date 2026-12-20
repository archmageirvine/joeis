package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A227367 a(0)=1, a(n+1) = a(0) + a(1)*a(2) + a(3)*a(4)*a(5) + a(6)*a(7)*a(8)*a(9) + ... + ...*a(n).
 * @author Georg Fischer
 */
public class A227367 extends CachedSequence {

  /** Construct the sequence. */
  public A227367() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    final int last = n - 1;
    Z sum = Z.ZERO;
    int i = 0;
    int k = 1;
    while (i <= last) {
      Z product = Z.ONE;
      int x = 1;
      while (x <= k) {
        product = product.multiply(a(i));
        ++i;
        if (i > last) {
          x = k;
        }
        ++x;
      }
      sum = sum.add(product);
      ++k;
    }
    return sum;
  }
}
