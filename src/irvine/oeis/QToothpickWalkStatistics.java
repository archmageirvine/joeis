package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts arcs, circles, and visible labels of the unit quarter-circle walk.
 * @author Gregory Morse
 */
public class QToothpickWalkStatistics extends AbstractSequence {

  /** Statistic of the walk. */
  protected enum Mode {
    CIRCLES, COMPLETION, ORDINATE, LABEL_SUM, ARCS
  }

  private final Sequence mWalk = new QToothpickWalk(QToothpickWalk.Mode.PRIME, false).skip(2);
  private final Mode mMode;
  private final Map<Long, Integer> mQuarters = new HashMap<>();
  private final Map<Long, Long> mLabels = new HashMap<>();
  private long mStep = 0;
  private long mCircles = 0;
  private long mArcs = 0;
  private int mX = 0;
  private int mY = 0;
  private int mCenterY = 0;
  private Z mLabelSum = Z.ZERO;
  private boolean mInitial = true;

  /**
   * Construct the required statistic.
   * @param mode statistic of the walk
   */
  protected QToothpickWalkStatistics(final Mode mode) {
    super(mode == Mode.COMPLETION || mode == Mode.ORDINATE ? 1 : 0);
    mMode = mode;
  }

  private void advance() {
    final int x = mWalk.next().intValueExact();
    final int y = mWalk.next().intValueExact();
    ++mStep;
    if (mMode == Mode.LABEL_SUM) {
      final Long old = mLabels.put(ToothpickLattice.point(x, y), mStep);
      mLabelSum = mLabelSum.add(mStep - (old == null ? 0L : old));
    } else {
      // The starting tangent alternates vertical/horizontal, fixing the
      // center and quadrant of each arc from its two endpoint coordinates.
      final boolean vertical = (mStep & 1) != 0;
      final int cx = vertical ? x : mX;
      mCenterY = vertical ? mY : y;
      final int quadrant = ((vertical ? mX : x) > cx ? 1 : 0) | ((vertical ? y : mY) > mCenterY ? 2 : 0);
      final long center = ToothpickLattice.point(cx, mCenterY);
      final int mask = mQuarters.getOrDefault(center, 0);
      final int updated = mask | 1 << quadrant;
      if (updated != mask) {
        mQuarters.put(center, updated);
        ++mArcs;
        if (updated == 15) {
          ++mCircles;
        }
      }
    }
    mX = x;
    mY = y;
  }

  @Override
  public Z next() {
    if (getOffset() == 1) {
      final long old = mCircles;
      do {
        advance();
      } while (mCircles == old);
      return Z.valueOf(mMode == Mode.COMPLETION ? mStep : mCenterY);
    }
    if (mInitial) {
      mInitial = false;
      return Z.ZERO;
    }
    advance();
    if (mMode == Mode.LABEL_SUM) {
      return mLabelSum;
    }
    return Z.valueOf(mMode == Mode.ARCS ? mArcs : mCircles);
  }
}
