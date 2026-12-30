package irvine.oeis.a370;

import java.util.function.BiFunction;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A370141 Expansion of g.f. A(x) satisfying Sum_{n&gt;=0} Product_{k=1..n} (x^k + A(x)) = 1 + 2*Sum_{n&gt;=1} x^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A370141 extends ImplicitOrdinarySum {

  /**
   * Construct the series.
   * @param c multiplier of A
   * @param step spacing of exponents in the product
   */
  protected A370141(final int c, final int step) {
    super(new BiFunction<Long, Series<Z>, Series<Z>>() {
      private Series<Z> mProduct;

      @Override
      public Series<Z> apply(final Long k, final Series<Z> s) {
        // Write A = x*s. Pair product k+1 with the matching theta monomial
        // before division, so that each coefficient is divisible by c.
        final Series<Z> a = RING.multiply(s, Z.valueOf(c));
        if (k == 1) {
          mProduct = RING.add(RING.one(), a);
        }
        mProduct = RING.cache(RING.multiply(mProduct, RING.add(a, RING.monomial(step * k))));
        final Series<Z> theta = RING.monomial(Z.valueOf(c + 1), step * k * (k + 1) / 2);
        return RING.divide(RING.subtract(theta, mProduct), Z.valueOf(c));
      }
    });
    setOffset(1);
  }

  /** Construct the sequence. */
  public A370141() {
    this(1, 1);
  }
}
