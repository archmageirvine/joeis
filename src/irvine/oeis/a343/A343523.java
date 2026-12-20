package irvine.oeis.a343;
// manually 2022-01-06

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A343523 a(0) = 1; a(n) = 2 * Sum_{k=1..n} binomial(n,k) * a(k-1).
 * @author Georg Fischer
 */
public class A343523 extends CachedSequence {

  protected int mMult;

  /** Construct the sequence. */
  public A343523() {
    this(2);
  }

  /**
   * Generic constructor with parameters
   * @param mult
   */
  public A343523(final int mult) {
    super(0);
    mMult = mult;
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(a(k - 1)));
    }
    return sum.multiply(mMult);
  }
}
