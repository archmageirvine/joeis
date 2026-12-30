package irvine.oeis.a178;

import java.util.function.BiFunction;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A178087 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Product_{k=1..n} A(k*x).
 * @author Gregory Morse
 */
public class A178087 extends ImplicitOrdinarySum {

  /**
   * Construct the series.
   * @param factor kth factor of the product
   */
  protected A178087(final BiFunction<Long, Series<Z>, Series<Z>> factor) {
    super(new BiFunction<Long, Series<Z>, Series<Z>>() {
      private Series<Z> mProduct = RING.one();

      @Override
      public Series<Z> apply(final Long k, final Series<Z> s) {
        mProduct = RING.cache(RING.multiply(mProduct, factor.apply(k, s)));
        return mProduct;
      }
    });
  }

  /** Construct the sequence. */
  public A178087() {
    this((k, s) -> dilate(s, Z.valueOf(k)));
  }

  /**
   * Replace x by c*x.
   * @param s series
   * @param c scale
   * @return the dilated series
   */
  protected static Series<Z> dilate(final Series<Z> s, final Z c) {
    return RING.hadamardMultiply(s, RING.inverse(RING.oneMinusXToTheN(c, 1)));
  }
}
