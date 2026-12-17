package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A030037 a(n+1) = Sum_{k=0..floor(2*n/5)} a(k) * a(n-k).
 * @author Sean A. Irvine
 */
public class A030037 extends CachedSequence {

  /** Construct the sequence. */
  public A030037() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 3) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k <= 2 * (n - 1) / 5; ++k) {
      sum = sum.add(a(k).multiply(a(n - 1 - k)));
    }
    return sum;
  }
}
