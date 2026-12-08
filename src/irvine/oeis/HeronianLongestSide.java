package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.PrimitiveHeronianTable.Triangle;

/**
 * Primitive Heronian triangles grouped by the largest side.
 * @author Gregory Morse
 */
public class HeronianLongestSide extends Sequence1 {

  /** Requested count or filter. */
  protected enum Mode {
    COUNT, ANY, NONE, ONE, SEVERAL
  }

  private final PrimitiveHeronianTable mTable = new PrimitiveHeronianTable();
  private final Map<Long, Long> mCounts = new HashMap<>();
  private final Mode mMode;
  private int mS = 1;
  private long mSide = 0;

  /**
   * Construct the sequence.
   * @param mode largest-side statistic
   */
  protected HeronianLongestSide(final Mode mode) {
    mMode = mode;
  }

  @Override
  public Z next() {
    while (true) {
      ++mSide;
      // Since the perimeter is at most 3*mSide, this exhausts
      // the possible semiperimeters for the current largest side.
      while (mS < mSide + mSide / 2) {
        for (final Triangle t : mTable.at(++mS)) {
          if (t.mC >= mSide) {
            mCounts.merge(t.mC, 1L, Long::sum);
          }
        }
      }
      final Long count = mCounts.remove(mSide);
      final long n = count == null ? 0 : count;
      if (mMode == Mode.COUNT) {
        return Z.valueOf(n);
      }
      if (mMode == Mode.ANY && n != 0 || mMode == Mode.NONE && n == 0
        || mMode == Mode.ONE && n == 1 || mMode == Mode.SEVERAL && n > 1) {
        return Z.valueOf(mSide);
      }
    }
  }
}
