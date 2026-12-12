package irvine.oeis;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts arrays with nondecreasing overlapping window maxima along both axes.
 * @author Gregory Morse
 */
public class MonotoneMaximumWindowArray extends UpperLeftTriangle {

  private final int mWindow;
  private final int mAllDigits;
  private final int mBits;
  private final int mStateMask;
  private final int mEmpty;
  private final int[][] mNext;
  private final int[] mAllowed;
  private final Strip mLine;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of consecutive values starting at zero
   * @param window length of the overlapping windows
   */
  public MonotoneMaximumWindowArray(final int offset, final int row, final int col, final int alphabet, final int window) {
    super(offset, row, col, -1);
    if (alphabet < 2 || alphabet > 4 || window < 2 || window > 3) {
      throw new IllegalArgumentException();
    }
    mWindow = window;
    mAllDigits = (1 << alphabet) - 1;
    final int radix = window + 1;
    final int[] powers = new int[alphabet];
    powers[0] = 1;
    for (int j = 1; j < alphabet; ++j) {
      powers[j] = radix * powers[j - 1];
    }
    final int[] index = new int[powers[alphabet - 1]];
    Arrays.fill(index, -1);
    final List<Integer> codes = new ArrayList<>();
    for (int n = 0; n < index.length; ++n) {
      boolean nondecreasing = true;
      for (int t = 1; t + 1 < alphabet; ++t) {
        nondecreasing &= n / powers[t - 1] % radix <= n / powers[t] % radix;
      }
      if (nondecreasing) {
        index[n] = codes.size();
        codes.add(n);
      }
    }
    mEmpty = index[index.length - 1];
    mBits = Integer.SIZE - Integer.numberOfLeadingZeros(codes.size() - 1);
    mStateMask = (1 << mBits) - 1;
    mAllowed = new int[codes.size()];
    mNext = new int[codes.size()][alphabet];
    for (int k = 0; k < codes.size(); ++k) {
      final int n = codes.get(k);
      // The t-th age is the time since a value >= t was last seen,
      // capped at the window length. These ages are nondecreasing.
      int max = 0;
      for (int t = 1; t < alphabet; ++t) {
        if (n / powers[t - 1] % radix < window) {
          max = t;
        }
      }
      mAllowed[k] = (2 << max) - 1;
      for (int digit = 0; digit < alphabet; ++digit) {
        int next = 0;
        for (int t = digit + 1; t < alphabet; ++t) {
          next += Math.min(window, 1 + n / powers[t - 1] % radix) * powers[t - 1];
        }
        mNext[k][digit] = index[next];
      }
    }
    mLine = new Strip(1);
    hasRAM(true);
  }

  private final class Strip {
    private final int mWidth;
    private final List<Z> mCounts = new ArrayList<>();
    private PackedProfileCounts mPacked;
    private Map<BigInteger, Z> mWide;

    private Strip(final int width) {
      mWidth = width;
      if ((long) (width + 1) * mBits < Long.SIZE) {
        mPacked = new PackedProfileCounts();
        long initial = mEmpty;
        for (int c = 0; c < width; ++c) {
          initial = initial << mBits | mEmpty;
        }
        mPacked.add(initial, 1, null);
      } else {
        mWide = new HashMap<>();
        final BigInteger empty = BigInteger.valueOf(mEmpty);
        BigInteger initial = empty;
        for (int c = 0; c < width; ++c) {
          initial = initial.shiftLeft(mBits).or(empty);
        }
        mWide.put(initial, Z.ONE);
      }
    }

    private int allowed(final int row, final int col, final int across, final int down) {
      return (col >= mWindow ? mAllowed[across] : mAllDigits)
        & (row >= mWindow ? mAllowed[down] : mAllDigits);
    }

    private Z packedStep(final int row, final int col, final int shift) {
      final PackedProfileCounts next = new PackedProfileCounts();
      final long clear = ~((long) mStateMask << shift | mStateMask);
      final boolean end = col + 1 == mWidth;
      Z total = Z.ZERO;
      for (int k = 0; k < mPacked.capacity(); ++k) {
        final long count = mPacked.count(k);
        if (count != 0) {
          final long key = mPacked.key(k);
          final Z large = count < 0 ? mPacked.large(key) : null;
          final int across = (int) key & mStateMask;
          final int down = (int) (key >>> shift) & mStateMask;
          int permitted = allowed(row, col, across, down);
          if (end && permitted != 0) {
            total = total.add((count < 0 ? large : Z.valueOf(count)).multiply(Integer.bitCount(permitted)));
          }
          while (permitted != 0) {
            final int d = Integer.numberOfTrailingZeros(permitted);
            next.add((key & clear) | (long) mNext[down][d] << shift | (end ? mEmpty : mNext[across][d]), count, large);
            permitted &= permitted - 1;
          }
        }
      }
      mPacked = next;
      return total;
    }

    private Z wideStep(final int row, final int col, final int shift) {
      final Map<BigInteger, Z> next = new HashMap<>();
      final BigInteger mask = BigInteger.valueOf(mStateMask);
      final BigInteger clear = mask.shiftLeft(shift).or(mask);
      final boolean end = col + 1 == mWidth;
      Z total = Z.ZERO;
      for (final Map.Entry<BigInteger, Z> e : mWide.entrySet()) {
        final BigInteger key = e.getKey();
        final int across = key.intValue() & mStateMask;
        final int down = key.shiftRight(shift).intValue() & mStateMask;
        int permitted = allowed(row, col, across, down);
        if (end && permitted != 0) {
          total = total.add(e.getValue().multiply(Integer.bitCount(permitted)));
        }
        while (permitted != 0) {
          final int d = Integer.numberOfTrailingZeros(permitted);
          final BigInteger child = key.andNot(clear).or(BigInteger.valueOf(mNext[down][d]).shiftLeft(shift))
            .or(BigInteger.valueOf(end ? mEmpty : mNext[across][d]));
          next.merge(child, e.getValue(), Z::add);
          permitted &= permitted - 1;
        }
      }
      mWide = next;
      return total;
    }

    private Z count(final int height) {
      while (mCounts.size() < height) {
        final int row = mCounts.size();
        Z total = Z.ZERO;
        for (int c = 0; c < mWidth; ++c) {
          final int shift = (c + 1) * mBits;
          total = mPacked != null ? packedStep(row, c, shift) : wideStep(row, c, shift);
        }
        mCounts.add(total);
      }
      return mCounts.get(height - 1);
    }
  }

  @Override
  public Z matrixElement(final int h, final int w) {
    final int width = Math.min(h, w);
    final int height = Math.max(h, w);
    if (width <= mWindow) {
      return width == 0 ? Z.ONE : mLine.count(height).pow(width);
    }
    // Rotate the board by 180 degrees. When a new digit arrives it is
    // at most the maximum of the preceding full window in each axis.
    return mStrips.computeIfAbsent(width, Strip::new).count(height);
  }
}
