package irvine.oeis.a032;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A032346 Essentially shifts 1 place right under inverse binomial transform.
 * @author Sean A. Irvine
 */
public class A032346 extends CachedSequence {

  /** Construct the sequence. */
  public A032346() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 1) {
      return Z.ONE;
    }
    Z sum = a(n - 1);
    for (int k = 0; k < n; ++k) {
      sum = sum.signedAdd(((n - k) & 1) != 0, Binomial.binomial(n, k).multiply(a(k)));
    }
    return sum;
  }
}
