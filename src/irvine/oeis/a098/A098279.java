package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A098279 a(n) = D(n,1)/2^n, where D(n,x) is triangle A098277.
 * @author Sean A. Irvine
 */
public class A098279 extends GfSequence {

  /** Construct the sequence. */
  public A098279() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.one();
      private long mK = 1;

      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          final Series<Q> prod = SQ.inverse(SQ.product(1, mK, j -> SQ.onePlusXToTheN(Q.valueOf(j * (j + 1) / 2), 1)));
          mS = SQ.add(mS, SQ.multiply(SQ.shift(prod, mK), Q.valueOf(Functions.FACTORIAL.z(mK).multiply(Functions.FACTORIAL.z(mK + 1)))));
          ++mK;
        }
        return mS.coeff(n);
      }
    });
  }
}
