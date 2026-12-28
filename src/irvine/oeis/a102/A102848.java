package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A102848 Number of partitions of n into Fibonacci number of integer parts.
 * @author Sean A. Irvine
 */
public class A102848 extends GfSequence {

  /** Construct the sequence. */
  public A102848() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 2;
      @Override
      public Q coeff(final long n) {
        if (n == 0) {
          return Q.ONE;
        }
        while (n >= Functions.FIBONACCI.l(mK)) {
          final long f = Functions.FIBONACCI.l(mK);
          final Series<Q> prod = SQ.product(1, f, SQ::oneMinusXToTheN);
          mS = SQ.add(mS, SQ.shift(SQ.inverse(prod), f));
          ++mK;
        }
        return mS.coeff(n);
      }
    });
  }
}
