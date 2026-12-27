package irvine.oeis.a307;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A307941 Number of evolutionary duplication-loss-histories of the complete binary species tree with 4 leaves.
 * @author Sean A. Irvine
 */
public class A307941 extends Sequence1 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final Series<Q> mGf;
  private int mN = 0;

  protected A307941(final int height) {
    Series<Q> f = RING.oneMinusXToTheN(Q.FOUR, 1);
    for (int k = 0; k < height; ++k) {
      f = RING.cache(RING.subtract(RING.subtract(RING.multiply(RING.sqrt(f), Q.SIX), RING.coerce(4)), f));
    }
    mGf = RING.sqrt(f);
  }

  /** Construct the sequence. */
  public A307941() {
    this(2);
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN).divide(-2).toZ();
  }
}
