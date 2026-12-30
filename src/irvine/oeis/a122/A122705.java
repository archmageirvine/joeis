package irvine.oeis.a122;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A122705 Dimension of the space of totally primitive elements of degree n in the Hopf algebra of parking functions, regarded as a bidendriform algebra.
 * @author Sean A. Irvine
 */
public class A122705 extends GfSequence {

  private static Series<Q> build() {
    final Series<Q> f = new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return n == 0 ? Q.ONE : Q.valueOf(Z.valueOf(n + 1).pow(n - 1));
      }
    };
    return SQ.divide(SQ.subtract(f, SQ.one()), SQ.square(f));
  }

  /** Construct the sequence. */
  public A122705() {
    super(1, build());
  }
}

