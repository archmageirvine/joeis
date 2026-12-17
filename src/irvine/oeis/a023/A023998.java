package irvine.oeis.a023;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A023998 Number of block permutations on an n-set which are uniform, i.e., corresponding blocks have same size.
 * @author Sean A. Irvine
 */
public class A023998 extends CachedSequence {

  /** Construct the sequence. */
  public A023998() {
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
      sum = sum.add(Binomial.binomial(n, k).multiply(Binomial.binomial(n - 1, k)).multiply(a(k)));
    }
    return sum;
  }
}
