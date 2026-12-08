package irvine.oeis.ca;

import java.util.function.LongPredicate;

import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Total or newly born population in a monotone lattice automaton.
 * @author Gregory Morse
 */
public class MonotoneLatticeGrowthSequence extends AbstractSequence {
  private final MonotoneLatticeGrowth mGrowth;
  private final boolean mCumulative;
  private final LongPredicate mProjection;
  private int mStage;
  private Z mTotal = Z.ZERO;

  /**
   * Construct the sequence, with the seed population at stage 1.
   * @param offset first index (0 or 1)
   * @param growth the automaton
   * @param cumulative true to count all active cells, false to count births
   * @param projection selected cells, or null to count all
   */
  protected MonotoneLatticeGrowthSequence(final int offset, final MonotoneLatticeGrowth growth,
                                          final boolean cumulative, final LongPredicate projection) {
    super(offset);
    mStage = offset - 1;
    mGrowth = growth;
    mCumulative = cumulative;
    mProjection = projection;
  }

  @Override
  public Z next() {
    if (++mStage == 0) {
      return Z.ZERO;
    }
    if (mStage > 1) {
      mGrowth.advance();
    }
    final int count = mProjection == null ? mGrowth.size() : mGrowth.size(mProjection);
    if (!mCumulative) {
      return Z.valueOf(count);
    }
    mTotal = mTotal.add(count);
    return mTotal;
  }
}
