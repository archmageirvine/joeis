package irvine.oeis.a098;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A098742 Number of indecomposable set partitions of [1..n] without singletons.
 * @author Sean A. Irvine
 */
public class A098742 extends GfSequence {

  private static Series<Q> f(final long k) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        if (n == 0) {
          return Q.ONE;
        }
        return SQ.subtract(SQ.x(), SQ.shift(SQ.inverse(SQ.subtract(SQ.one(), SQ.multiply(SQ.shift(SQ.inverse(f(k + 1)), 1), Q.valueOf(k + 1)))), 1)).coeff(n);
      }
    };
  }

  /** Construct the sequence. */
  public A098742() {
    super(0, SQ.subtract(SQ.one(), f(0)));
  }
}
