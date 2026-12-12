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
 * Counts color orbits of rectangles with distinct-color restrictions on consecutive triples.
 * @author Gregory Morse
 */
public class TripleColorOrbitArray extends UpperLeftTriangle {

  /** Permitted numbers of distinct colors in a triple. */
  public enum Colors {
    /** No restriction. */
    ANY(14),
    /** Exactly two colors. */
    TWO(4),
    /** One or two colors. */
    ONE_OR_TWO(6),
    /** One or three colors. */
    ONE_OR_THREE(10),
    /** Two or three colors. */
    TWO_OR_THREE(12);

    private final int mMask;

    Colors(final int mask) {
      mMask = mask;
    }

    private boolean allows(final int a, final int b, final int c) {
      final int distinct = a == b ? (a == c ? 1 : 2) : a == c || b == c ? 2 : 3;
      return (mMask & (1 << distinct)) != 0;
    }
  }

  private final int mPalette;
  private final Colors mHorizontal;
  private final Colors mVertical;
  private final Colors mDiagonal;
  private final Colors mAntidiagonal;
  private final Map<Long, List<Z>> mCompleted = new HashMap<>();
  private Strip mStrip;

  /**
   * Define the palette and the horizontal, vertical and diagonal constraints.
   * @param palette maximum number of available colors
   * @param horizontal horizontal triple restriction
   * @param vertical vertical triple restriction
   * @param diagonal northwest-to-southeast triple restriction
   * @param antidiagonal northeast-to-southwest triple restriction
   */
  public TripleColorOrbitArray(final int palette, final Colors horizontal, final Colors vertical,
                              final Colors diagonal, final Colors antidiagonal) {
    super(1, 1, 1, -1);
    if (palette < 2 || palette > 5) {
      throw new IllegalArgumentException();
    }
    mPalette = palette;
    mHorizontal = horizontal;
    mVertical = vertical;
    mDiagonal = diagonal;
    mAntidiagonal = antidiagonal;
    hasRAM(true);
  }

  private final class Strip {
    private final long mKey;
    private final int mWidth;
    private final Colors mRowRule;
    private final Colors mColumnRule;
    private final int mHistory;
    private final int mBits;
    private final int mMask;
    private final boolean mPacked;
    private final List<Z> mTotals = new ArrayList<>();
    private Map<Number, Z> mCounts;
    private int mLength = 0;
    private int mSize = 0;

    Strip(final long key, final int width, final Colors row, final Colors column) {
      mKey = key;
      mWidth = width;
      mRowRule = row;
      mColumnRule = column;
      mHistory = mDiagonal != Colors.ANY ? 2 * width + 2
        : mColumnRule != Colors.ANY ? 2 * width : mAntidiagonal != Colors.ANY ? 2 * width - 2 : 2;
      mBits = mPalette <= 4 ? 2 : 3;
      mMask = (1 << mBits) - 1;
      mPacked = (long) mHistory * mBits + 3 <= Long.SIZE;
      mCounts = mPacked ? Map.of(0L, Z.ONE) : Map.of(BigInteger.ZERO, Z.ONE);
      mTotals.add(Z.ONE);
    }

    private int decode(final Number key, final int[] digits) {
      int active = 0;
      if (mPacked) {
        long packed = key.longValue() >>> 3;
        for (int i = 0; i < mSize; ++i) {
          digits[i] = (int) packed & mMask;
          active = Math.max(active, digits[i] + 1);
          packed >>>= mBits;
        }
      } else {
        BigInteger packed = ((BigInteger) key).shiftRight(3);
        for (int i = 0; i < mSize; ++i) {
          digits[i] = packed.intValue() & mMask;
          active = Math.max(active, digits[i] + 1);
          packed = packed.shiftRight(mBits);
        }
      }
      return active;
    }

    private int remap(final int color, final int[] labels, final int nextLabel) {
      if (labels[color] < 0) {
        labels[color] = nextLabel;
      }
      return labels[color];
    }

    private void transfer(final Map<Number, Z> next, final Number old, final Z weight, final int[] digits,
                          final int[] labels, final int col) {
      final int seen = old.intValue() & 7;
      final int active = decode(old, digits);
      final boolean h = col >= 2 && mRowRule != Colors.ANY;
      final boolean v = mLength >= 2 && mColumnRule != Colors.ANY;
      final boolean d = mLength >= 2 && col >= 2 && mDiagonal != Colors.ANY;
      final boolean a = mLength >= 2 && col + 2 < mWidth && mAntidiagonal != Colors.ANY;
      final int retained = Math.min(mSize, mHistory - 1);
      for (int x = 0; x < Math.min(active + 1, mPalette); ++x) {
        if (h && !mRowRule.allows(x, digits[0], digits[1])
          || v && !mColumnRule.allows(x, digits[mWidth - 1], digits[2 * mWidth - 1])
          || d && !mDiagonal.allows(x, digits[mWidth], digits[2 * mWidth + 1])
          || a && !mAntidiagonal.allows(x, digits[mWidth - 2], digits[2 * mWidth - 3])) {
          continue;
        }
        Arrays.fill(labels, -1);
        labels[x] = 0;
        int nextLabel = 1;
        long bits = 0;
        BigInteger large = mPacked ? null : BigInteger.ZERO;
        for (int i = 0; i < retained; ++i) {
          final int color = remap(digits[i], labels, nextLabel);
          nextLabel = Math.max(nextLabel, color + 1);
          final int shift = 3 + (i + 1) * mBits;
          if (mPacked) {
            bits |= (long) color << shift;
          } else if (color != 0) {
            large = large.or(BigInteger.valueOf(color).shiftLeft(shift));
          }
        }
        // A forgotten color is already used globally. A fresh color
        // is unique in first-occurrence order, even though several are available.
        final int oldChoices = x < active ? 1 : seen - active;
        if (oldChoices > 0) {
          final Number key = mPacked ? bits | seen : large.or(BigInteger.valueOf(seen));
          next.merge(key, oldChoices == 1 ? weight : weight.multiply(oldChoices), Z::add);
        }
        if (x == active && seen < mPalette) {
          final Number key = mPacked ? bits | (seen + 1) : large.or(BigInteger.valueOf(seen + 1));
          next.merge(key, weight, Z::add);
        }
      }
    }

    private void extend() {
      final int[] digits = new int[mHistory];
      final int[] labels = new int[mPalette];
      for (int col = 0; col < mWidth; ++col) {
        final Map<Number, Z> next = new HashMap<>();
        for (final Map.Entry<Number, Z> p : mCounts.entrySet()) {
          transfer(next, p.getKey(), p.getValue(), digits, labels, col);
        }
        mCounts = next;
        mSize = Math.min(mSize + 1, mHistory);
      }
      ++mLength;
      Z total = Z.ZERO;
      for (final Z count : mCounts.values()) {
        total = total.add(count);
      }
      mTotals.add(total);
    }

    Z count(final int height) {
      while (mLength < height) {
        extend();
      }
      return mTotals.get(height);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k) + 2;
    final int height = Math.max(n, k) + 2;
    final boolean transposed = n < k && mHorizontal != mVertical;
    final long key = ((long) width << 1) + (transposed ? 1 : 0);
    if (mStrip != null && mStrip.mKey == key) {
      return mStrip.count(height);
    }
    final List<Z> old = mCompleted.get(key);
    if (old != null && old.size() > height) {
      return old.get(height);
    }
    if (mStrip != null) {
      mCompleted.put(mStrip.mKey, mStrip.mTotals);
    }
    mStrip = new Strip(key, width, transposed ? mVertical : mHorizontal, transposed ? mHorizontal : mVertical);
    return mStrip.count(height);
  }
}
