package irvine.oeis.a067;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A067145 Shifts left under reversion.
 * @author Sean A. Irvine
 */
public class A067145 extends Sequence1 {

  private final List<Q> mTerms = new ArrayList<>();
  private final Series<Q> mInverse;

  /** Construct the sequence. */
  public A067145() {
    mTerms.add(Q.ZERO);
    mTerms.add(Q.ONE);
    mInverse = SeriesRing.SQ.reversion(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return mTerms.get((int) n);
      }
    });
  }

  protected Q coefficient(final int n, final Q prev) {
    return prev;
  }

  protected Z scale(final int n, final Q term) {
    return term.toZ();
  }

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    final Q term = coefficient(mN, mInverse.coeff(mN - 1));
    mTerms.add(term);
    return scale(mN, term);
  }
}
