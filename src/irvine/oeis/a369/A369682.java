package irvine.oeis.a369;

import java.util.function.BiFunction;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A369682 Expansion of g.f. A(x) satisfying Sum_{n&gt;=0} (-1)^n * x^n * Product_{k=0..n} (x^k + A(x)) = theta_2(x^(1/2)) / x^(1/8).
 * @author Gregory Morse
 */
public class A369682 extends ImplicitOrdinarySum {

  /**
   * Construct the series.
   * @param triangular use triangular rather than square exponents
   * @param alternating alternate the products
   */
  protected A369682(final boolean triangular, final boolean alternating) {
    super(new BiFunction<Long, Series<Z>, Series<Z>>() {
      private Series<Z> mProduct;

      @Override
      public Series<Z> apply(final Long k, final Series<Z> s) {
        if (k == 1) {
          mProduct = RING.add(s, RING.monomial(triangular ? 0 : 1));
        }
        mProduct = RING.cache(RING.multiply(mProduct, RING.add(s, RING.monomial(triangular ? k : 2 * k + 1))));
        final long shift = triangular ? k * (k - 1) / 2 : k * (k - 1);
        final Series<Z> theta = RING.monomial(!alternating && (k & 1) != 0 ? Z.TWO.negate() : Z.TWO, shift);
        final Series<Z> rhs = k == 1 && !triangular ? RING.subtract(theta, RING.one()) : theta;
        return alternating && (k & 1) != 0 ? RING.add(rhs, mProduct) : RING.subtract(rhs, mProduct);
      }
    });
  }

  /** Construct the sequence. */
  public A369682() {
    this(true, true);
  }
}
