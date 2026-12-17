package irvine.oeis.a056;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A056112 a(1) = 1; a(m+1) = sum_{k=1 to m} [max(m, a(k))].
 * @author Sean A. Irvine
 */
public class A056112 extends CachedSequence {

  /** Construct the sequence. */
  public A056112() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    final Z m = Z.valueOf(n);
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(a(k).max(m));
    }
    return sum;
  }
}
