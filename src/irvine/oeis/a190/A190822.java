package irvine.oeis.a190;

import java.util.function.BiFunction;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A190822 G.f. satisfies: A(x) = Product_{n&gt;=1} (1 + x^n) * (1 + x^(2n)*A(x)).
 * @author Gregory Morse
 */
public class A190822 extends ImplicitOrdinarySum {

  /**
   * Construct the series.
   * @param factor kth factor minus one, divided by x^k
   */
  protected A190822(final BiFunction<Long, Series<Z>, Series<Z>> factor) {
    super(new BiFunction<Long, Series<Z>, Series<Z>>() {
      private Series<Z> mProduct = RING.one();

      @Override
      public Series<Z> apply(final Long k, final Series<Z> s) {
        // Telescope the partial products. The kth difference starts at x^k.
        final Series<Z> delta = RING.multiply(mProduct, factor.apply(k, s));
        mProduct = RING.cache(RING.add(mProduct, RING.shift(delta, k)));
        return delta;
      }
    });
  }

  /** Construct the sequence. */
  public A190822() {
    this((k, s) -> RING.add(RING.one(), RING.shift(RING.multiply(RING.onePlusXToTheN(k), s), k)));
  }
}
