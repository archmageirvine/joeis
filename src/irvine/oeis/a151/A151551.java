package irvine.oeis.a151;

import irvine.math.z.Z;
import irvine.oeis.gf.DyadicTrinomialProduct;

/**
 * A151551 G.f.: (1 + 3x) * Product_{n&gt;=1} (1 + x^(2^n-1) + 2*x^(2^n)).
 * @author Gregory Morse
 */
public class A151551 extends DyadicTrinomialProduct {

  private final int mMultiplier;
  private Z mPrev = Z.ZERO;

  /**
   * Construct the product with an extra linear factor.
   * @param multiplier coefficient of x in the linear factor
   * @param weight weight of the higher power in each trinomial
   */
  protected A151551(final int multiplier, final int weight) {
    super(1, 1, weight);
    mMultiplier = multiplier;
  }

  /** Construct the sequence. */
  public A151551() {
    this(3, 2);
  }

  @Override
  public Z next() {
    final Z t = super.next();
    final Z res = t.add(mPrev.multiply(mMultiplier));
    mPrev = t;
    return res;
  }
}
