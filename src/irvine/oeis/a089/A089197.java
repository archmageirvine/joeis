package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A089197 Nonadjacent Fibonacci currency: number of ways to make change for n units in a currency system with coins of value 1, 2, 5, 13, 34, 89, ..., Fibonacci(2k-1).
 * @author Sean A. Irvine
 */
public class A089197 extends GfSequence {

  /** Construct the sequence. */
  public A089197() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mProd = SQ.one();
      private long mK = 1;

      @Override
      public Q coeff(final long n) {
        while (n >= Functions.FIBONACCI.l(mK)) {
          mProd = SQ.multiply(mProd, SQ.inverse(SQ.oneMinusXToTheN(Functions.FIBONACCI.l(mK))));
          mK += 2;
        }
        return mProd.coeff(n);
      }
    });
  }
}
