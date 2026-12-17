package irvine.oeis.array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * City block matches with the effect of the processed cells packed into a word.
 * @author Gregory Morse
 */
public class CityBlockStrip extends CityBlockMatches {

  private final int mMin;
  private final int mMax;
  private final Map<Integer, List<Z>> mValues = new HashMap<>();
  private Map<Long, Z> mStates;
  private int mWidth;
  private int mHeight;
  private long mDeadlines;
  private long mStarts;
  private long mNeeds;
  private final long[] mSupported;
  private final long[] mNewNeed;
  private final long[] mClear;
  private final long[] mSupply;

  /**
   * Construct the array by antidiagonals.
   * @param min smallest allowed entry
   * @param max largest allowed entry
   */
  public CityBlockStrip(final int min, final int max) {
    super(min, max);
    mMin = min;
    mMax = max;
    mSupported = new long[max + 1];
    mNewNeed = new long[max + 1];
    mClear = new long[max + 1];
    mSupply = new long[max + 1];
  }

  // Each z has two queues of length z * width. One marks future cells already
  // supported by a z. The other tracks earlier z's still requiring a partner,
  // indexed by the time left until their last possible match.
  private void prepare(final int col) {
    mDeadlines = 0;
    mStarts = 0;
    mNeeds = 0;
    int start = 0;
    for (int z = 1; z <= mMax; ++z) {
      final int len = mWidth * z;
      mSupported[z] = 1L << start;
      mNewNeed[z] = 1L << (start + 2 * len - 1);
      mDeadlines |= 1L << (start + len);
      mStarts |= mSupported[z];
      mNeeds |= ((1L << len) - 1) << (start + len);
      mClear[z] = 0;
      mSupply[z] = 0;
      for (int c = 0; c < mWidth; ++c) {
        final int rows = z - Math.abs(col - c);
        final int ahead = rows * mWidth + c - col;
        final int behind = rows * mWidth + col - c;
        if (ahead > 0) {
          mSupply[z] |= 1L << (start + ahead - 1);
        }
        if (behind > 0) {
          mClear[z] |= 1L << (start + 2 * len - behind);
        }
      }
      start += 2 * len;
    }
  }

  private void advance(final int col) {
    prepare(col);
    final Map<Long, Z> next = new HashMap<>();
    for (final Map.Entry<Long, Z> e : mStates.entrySet()) {
      final long state = e.getKey();
      for (int z = mMin; z <= mMax; ++z) {
        final long left = state & ~mClear[z];
        if ((left & mDeadlines) == 0) {
          final long need = (state & mSupported[z]) == 0 ? mNewNeed[z] : 0;
          final long key = ((left & ~mStarts) >>> 1) | need | mSupply[z];
          next.merge(key, e.getValue(), Z::add);
        }
      }
    }
    mStates = next;
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    final int width = Math.min(i, j);
    final int height = Math.max(i, j);
    if ((long) width * mMax * (mMax + 1) > Long.SIZE) {
      return super.matrixElement(i, j);
    }
    final List<Z> values = mValues.computeIfAbsent(width, k -> new ArrayList<>());
    if (height <= values.size()) {
      return values.get(height - 1);
    }
    if (width != mWidth) {
      mWidth = width;
      mHeight = 0;
      mStates = Map.of(0L, Z.ONE);
    }
    while (mHeight < height) {
      for (int col = 0; col < width; ++col) {
        advance(col);
      }
      if (++mHeight > values.size()) {
        Z total = Z.ZERO;
        for (final Map.Entry<Long, Z> e : mStates.entrySet()) {
          if ((e.getKey() & mNeeds) == 0) {
            total = total.add(e.getValue());
          }
        }
        values.add(total);
      }
    }
    return values.get(height - 1);
  }
}
