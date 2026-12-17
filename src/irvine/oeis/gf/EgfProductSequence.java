package irvine.oeis.gf;

import java.util.function.LongFunction;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.series.SeriesRing;

/**
 * Exponential generating functions given by products of factors F_k(x^k).
 * @author Gregory Morse
 */
public class EgfProductSequence extends EgfSequence {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;

  private static Series<Q> product(final LongFunction<Series<Q>> factor) {
    return new AbstractInfiniteSeries<>() {
      private Series<Q> mProduct = RING.one();
      private long mK = 0;

      @Override
      public Q coeff(final long n) {
        while (mK < n) {
          ++mK;
          mProduct = RING.multiply(mProduct, RING.substitute(factor.apply(mK), mK));
        }
        return mProduct.coeff(n);
      }
    };
  }

  /**
   * Construct the product with factors of constant coefficient one.
   * @param factor map k to F_k(x)
   */
  protected EgfProductSequence(final LongFunction<Series<Q>> factor) {
    super(0, product(factor));
  }

  private static Series<Q> product(final Series<Q> factor) {
    return product(k -> factor);
  }

  /**
   * Construct the product of F(x^k).
   * @param step increment between extracted powers
   * @param factor F(x) with constant coefficient one
   */
  protected EgfProductSequence(final int step, final String factor) {
    super(0, step, product(SeriesParser.parse(factor)));
  }
}
