package irvine.oeis.a117;

import irvine.math.MemoryFunction1;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A117629 Number of Gorenstein partitions of n, i.e., those partitions of n whose corresponding Schubert variety has a Gorenstein homogeneous coordinate ring, or equivalently those partitions of n which, when regarded as order ideals of PxP (where P={1,2,...}), have all maximal chains of the same length.
 * @author Sean A. Irvine
 */
public class A117629 extends GfSequence {

  private static Series<Q> build() {
    final MemoryFunction1<Series<Q>> p = new MemoryFunction1<>() {
      @Override
      protected Series<Q> compute(final int m) {
        if (m == 0) {
          return SQ.x();
        }
        return SQ.sum(0, m - 1, j -> SQ.shift(get(j), j * (m - j)));
      }
    };
    return new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 1;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mS = SQ.add(mS, SQ.subtract(p.get(mK), SQ.one()));
          ++mK;
        }
        return mS.coeff(n);
      }
    };
  }

  /** Construct the sequence. */
  public A117629() {
    super(1, SQ.shift(build(), -1));
  }
}

