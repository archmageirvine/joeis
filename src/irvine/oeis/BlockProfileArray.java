package irvine.oeis;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Exact row transfer for array rules on adjacent 2 by 2 block signatures.
 * @author Gregory Morse
 */
abstract class BlockProfileArray extends UpperLeftTriangle {

  enum Comparison {
    NONE(0), SAME(2), DIFFERENT(2), CROSS_SAME(2), CROSS_DIFFERENT(2),
    REVERSE_SAME(2), REVERSE_DIFFERENT(2), INCREASING(2), BOTH_MONOTONE(4), UNEQUAL_SCORE(4);

    private final int mBits;

    Comparison(final int bits) {
      mBits = bits;
    }

    private int project(final int z) {
      switch (this) {
        case NONE:
          return 0;
        case CROSS_SAME:
        case CROSS_DIFFERENT:
        case REVERSE_SAME:
        case REVERSE_DIFFERENT:
          return z >>> 2;
        case BOTH_MONOTONE:
        case UNEQUAL_SCORE:
          return z;
        default:
          return z & 3;
      }
    }

    private boolean accepts(final int previous, final int current) {
      switch (this) {
        case SAME:
        case CROSS_SAME:
          return previous == (current & 3);
        case DIFFERENT:
        case CROSS_DIFFERENT:
          return previous != (current & 3);
        case REVERSE_SAME:
          return previous == (current >>> 2);
        case REVERSE_DIFFERENT:
          return previous != (current >>> 2);
        case INCREASING:
          return previous <= (current & 3);
        case UNEQUAL_SCORE:
          return previous != current;
        case BOTH_MONOTONE:
          return (previous & 3) <= (current & 3) && (previous >>> 2) >= (current >>> 2);
        default:
          return true;
      }
    }
  }

  @FunctionalInterface
  interface TileScore {
    int score(int a, int b, int c, int d, int required);
  }

  private static final int UNRESTRICTED = 16;
  private final int mAlphabet;
  private final int mDigitBits;
  private final int mDigitMask;
  private final TileScore mScore;
  private final Comparison mHorizontal;
  private final Comparison mVertical;
  private final boolean mTransposeInvariant;
  private final int[] mRequired;
  private final Map<Integer, List<Strip>> mForward = new HashMap<>();
  private final Map<Integer, List<Strip>> mTransposed = new HashMap<>();
  private List<Transition> mForwardTransitions;
  private List<Transition> mTransposedTransitions;

  BlockProfileArray(final int alphabet, final Comparison horizontal, final Comparison vertical,
                    final boolean transposeInvariant, final TileScore score, final int... required) {
    super(1, 1, 1, -1);
    if (alphabet < 2 || alphabet > 4) {
      throw new IllegalArgumentException();
    }
    mAlphabet = alphabet;
    mDigitBits = alphabet == 2 ? 1 : 2;
    mDigitMask = (1 << mDigitBits) - 1;
    mHorizontal = horizontal;
    mVertical = vertical;
    mTransposeInvariant = transposeInvariant;
    mRequired = required.length == 0 ? new int[] {-1} : required.clone();
    mScore = score;
    hasRAM(true);
  }

  private class Transition {
    private final Comparison mLeft;
    private final Comparison mAbove;
    private final long[] mNext = new long[(UNRESTRICTED + 1) * (UNRESTRICTED + 1) * (1 << (3 * mDigitBits))];

    Transition(final int required, final boolean transpose) {
      mLeft = transpose ? mVertical : mHorizontal;
      mAbove = transpose ? mHorizontal : mVertical;
      for (int a = 0; a < mAlphabet; ++a) {
        for (int b = 0; b < mAlphabet; ++b) {
          for (int c = 0; c < mAlphabet; ++c) {
            for (int d = 0; d < mAlphabet; ++d) {
              final int s = transpose ? mScore.score(a, c, b, d, required) : mScore.score(a, b, c, d, required);
              if (s >= 0) {
                for (int left = 0; left <= UNRESTRICTED; ++left) {
                  if (left == UNRESTRICTED || mLeft.accepts(left, s)) {
                    for (int above = 0; above <= UNRESTRICTED; ++above) {
                      if (above == UNRESTRICTED || mAbove.accepts(above, s)) {
                        mNext[index(a, b, c, left, above)] |= (1L + (mLeft.project(s) | mAbove.project(s) << 4)) << (9 * d);
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }

    private int index(final int a, final int b, final int c, final int left, final int above) {
      return (((left * (UNRESTRICTED + 1) + above) << mDigitBits | a) << mDigitBits | b) << mDigitBits | c;
    }

    private long next(final int a, final int b, final int c, final int left, final int above) {
      return mNext[index(a, b, c, left, above)];
    }
  }

  private abstract class Strip {
    final Transition mTransition;
    final int mWidth;
    final int mTop;
    final int mRawBits;
    final int mLeftShift;
    final int mLeftBits;
    final int mScoreBits;
    final int mScoreMask;
    private final List<Z> mTotals = new ArrayList<>();

    Strip(final int width, final Transition transition) {
      mTransition = transition;
      mWidth = width;
      mTop = (width - 1) * mDigitBits;
      mRawBits = (width + 1) * mDigitBits;
      mScoreBits = transition.mAbove.mBits;
      mLeftBits = transition.mLeft == transition.mAbove ? 0 : transition.mLeft.mBits;
      mScoreMask = (1 << mScoreBits) - 1;
      mLeftShift = mRawBits + (width - 1) * mScoreBits;
      mTotals.add(Z.ONE);
    }

    abstract void advance(int row, int col);

    abstract Z total();

    Z count(final int height) {
      while (mTotals.size() <= height) {
        for (int col = 0; col < mWidth; ++col) {
          advance(mTotals.size() - 1, col);
        }
        mTotals.add(total());
      }
      return mTotals.get(height);
    }
  }

  private interface Profile {
    void add(long key, long count, Z large);

    int next(int start);

    long key(int slot);

    long count(int slot);

    Z large(long key);
  }

  private static final class SparseProfile implements Profile {
    private final PackedProfileCounts mCounts = new PackedProfileCounts();

    @Override
    public void add(final long key, final long count, final Z large) {
      mCounts.add(key, count, large);
    }

    @Override
    public int next(int start) {
      while (start < mCounts.capacity()) {
        if (mCounts.count(start) != 0) {
          return start;
        }
        ++start;
      }
      return -1;
    }

    @Override
    public long key(final int slot) {
      return mCounts.key(slot);
    }

    @Override
    public long count(final int slot) {
      return mCounts.count(slot);
    }

    @Override
    public Z large(final long key) {
      return mCounts.large(key);
    }
  }

  private static final class DenseProfile implements Profile {
    private final BitSet mActive = new BitSet();
    private final long[] mSmall;
    private final Z[] mLarge;

    private DenseProfile(final int bits) {
      mSmall = new long[1 << bits];
      mLarge = new Z[mSmall.length];
    }

    @Override
    public void add(final long key, final long count, final Z large) {
      final int k = (int) key;
      final long old = mSmall[k];
      if (old == 0) {
        mActive.set(k);
      }
      if (count > 0 && old >= 0 && count <= Long.MAX_VALUE - old) {
        mSmall[k] = old + count;
      } else {
        final Z value = count > 0 ? Z.valueOf(count) : large;
        mLarge[k] = old == 0 ? value : value.add(old > 0 ? Z.valueOf(old) : mLarge[k]);
        mSmall[k] = -1;
      }
    }

    @Override
    public int next(final int start) {
      return mActive.nextSetBit(start);
    }

    @Override
    public long key(final int slot) {
      return slot;
    }

    @Override
    public long count(final int slot) {
      return mSmall[slot];
    }

    @Override
    public Z large(final long key) {
      return mLarge[(int) key];
    }

    private void clear() {
      for (int k = next(0); k >= 0; k = next(k + 1)) {
        mSmall[k] = 0;
        mLarge[k] = null;
      }
      mActive.clear();
    }
  }

  private final class PackedStrip extends Strip {
    private final long mRawMask;
    private final long mClearLeft;
    private Profile mCounts;
    private DenseProfile mSpare;

    PackedStrip(final int width, final Transition transition) {
      super(width, transition);
      mRawMask = (1L << mRawBits) - 1;
      mClearLeft = ~(((1L << mLeftBits) - 1) << mLeftShift);
      final int bits = mLeftShift + mLeftBits;
      if (bits <= 19) {
        mCounts = new DenseProfile(bits);
        mSpare = new DenseProfile(bits);
      } else {
        mCounts = new SparseProfile();
      }
      mCounts.add(0, 1, null);
    }

    @Override
    void advance(final int row, final int col) {
      final Profile next = mSpare == null ? new SparseProfile() : mSpare;
      final boolean test = row > 0 && col > 0;
      final boolean end = col + 1 == mWidth;
      final int shift = mRawBits + (col - 1) * mScoreBits;
      final long setMask = test ? (long) mScoreMask << shift : 0;
      final long rawMask = end ? mRawMask >>> mDigitBits : mRawMask;
      for (int p = mCounts.next(0); p >= 0; p = mCounts.next(p + 1)) {
        final long count = mCounts.count(p);
        if (count != 0) {
          final long key = mCounts.key(p);
          final Z large = count < 0 ? mCounts.large(key) : null;
          final long raw = key << mDigitBits & rawMask;
          final long profile = key & ~mRawMask & mClearLeft & ~setMask;
          final int topLeft = (int) (key >>> (mTop + mDigitBits)) & mDigitMask;
          final int top = (int) (key >>> mTop) & mDigitMask;
          final int bottomLeft = (int) key & mDigitMask;
          final int left = col > 1
            ? mLeftBits == 0 ? (int) (key >>> (shift - mScoreBits)) & mScoreMask : (int) (key >>> mLeftShift) & 15
            : UNRESTRICTED;
          final int above = row > 1 ? (int) (key >>> shift) & mScoreMask : UNRESTRICTED;
          final long options = test ? mTransition.next(topLeft, top, bottomLeft, left, above) : -1;
          for (int cell = 0; cell < mAlphabet; ++cell) {
            final int choice = test ? (int) (options >>> (9 * cell)) & 511 : 1;
            if (choice != 0) {
              final int s = choice - 1;
              final long newLeft = end || mLeftBits == 0 ? 0 : (long) (s & 15) << mLeftShift;
              final long newAbove = test ? (long) (s >>> 4) << shift : 0;
              next.add(raw | profile | cell | newAbove | newLeft, count, large);
            }
          }
        }
      }
      if (mSpare != null) {
        mSpare = (DenseProfile) mCounts;
        mSpare.clear();
      }
      mCounts = next;
    }

    @Override
    Z total() {
      Z total = Z.ZERO;
      for (int p = mCounts.next(0); p >= 0; p = mCounts.next(p + 1)) {
        final long count = mCounts.count(p);
        if (count != 0) {
          total = total.add(count < 0 ? mCounts.large(mCounts.key(p)) : Z.valueOf(count));
        }
      }
      return total;
    }
  }

  private final class WideStrip extends Strip {
    private final BigInteger mRawMask;
    private final BigInteger mLeftMask;
    private Map<BigInteger, Z> mCounts = new HashMap<>();

    WideStrip(final int width, final Transition transition) {
      super(width, transition);
      mRawMask = BigInteger.ONE.shiftLeft(mRawBits).subtract(BigInteger.ONE);
      mLeftMask = BigInteger.valueOf((1 << mLeftBits) - 1).shiftLeft(mLeftShift);
      mCounts.put(BigInteger.ZERO, Z.ONE);
    }

    @Override
    void advance(final int row, final int col) {
      final Map<BigInteger, Z> next = new HashMap<>();
      final boolean test = row > 0 && col > 0;
      final boolean end = col + 1 == mWidth;
      final int shift = mRawBits + (col - 1) * mScoreBits;
      final BigInteger clear = mRawMask.or(mLeftMask).or(test ? BigInteger.valueOf(mScoreMask).shiftLeft(shift) : BigInteger.ZERO);
      final BigInteger rawMask = end ? mRawMask.shiftRight(mDigitBits) : mRawMask;
      for (final Map.Entry<BigInteger, Z> e : mCounts.entrySet()) {
        final BigInteger key = e.getKey();
        final BigInteger base = key.andNot(clear).or(key.shiftLeft(mDigitBits).and(rawMask));
        final int topLeft = key.shiftRight(mTop + mDigitBits).intValue() & mDigitMask;
        final int top = key.shiftRight(mTop).intValue() & mDigitMask;
        final int bottomLeft = key.intValue() & mDigitMask;
        final int left = col > 1
          ? mLeftBits == 0 ? key.shiftRight(shift - mScoreBits).intValue() & mScoreMask : key.shiftRight(mLeftShift).intValue() & 15
          : UNRESTRICTED;
        final int above = row > 1 ? key.shiftRight(shift).intValue() & mScoreMask : UNRESTRICTED;
        final long options = test ? mTransition.next(topLeft, top, bottomLeft, left, above) : -1;
        for (int cell = 0; cell < mAlphabet; ++cell) {
          final int choice = test ? (int) (options >>> (9 * cell)) & 511 : 1;
          if (choice != 0) {
            final int s = choice - 1;
            final BigInteger newLeft = end || mLeftBits == 0 ? BigInteger.ZERO : BigInteger.valueOf(s & 15).shiftLeft(mLeftShift);
            final BigInteger newAbove = test ? BigInteger.valueOf(s >>> 4).shiftLeft(shift) : BigInteger.ZERO;
            next.merge(base.or(newAbove).or(newLeft).or(BigInteger.valueOf(cell)), e.getValue(), Z::add);
          }
        }
      }
      mCounts = next;
    }

    @Override
    Z total() {
      Z total = Z.ZERO;
      for (final Z value : mCounts.values()) {
        total = total.add(value);
      }
      return total;
    }
  }

  private Strip strip(final int width, final Transition transition, final boolean wide) {
    final int leftBits = transition.mLeft == transition.mAbove ? 0 : transition.mLeft.mBits;
    final long bits = ((long) width + 1) * mDigitBits + (long) (width - 1) * transition.mAbove.mBits + leftBits;
    return bits < Long.SIZE && !wide ? new PackedStrip(width, transition) : new WideStrip(width, transition);
  }

  private List<Transition> transitions(final boolean transpose) {
    List<Transition> transitions = transpose ? mTransposedTransitions : mForwardTransitions;
    if (transitions == null) {
      transitions = new ArrayList<>();
      for (final int required : mRequired) {
        transitions.add(new Transition(required, transpose));
      }
      if (transpose) {
        mTransposedTransitions = transitions;
      } else {
        mForwardTransitions = transitions;
      }
    }
    return transitions;
  }

  private List<Strip> strips(final int width, final boolean transpose, final boolean wide) {
    final List<Strip> result = new ArrayList<>();
    for (final Transition transition : transitions(transpose)) {
      result.add(strip(width, transition, wide));
    }
    return result;
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    final boolean transpose = i < j && !mTransposeInvariant;
    final Map<Integer, List<Strip>> strips = transpose ? mTransposed : mForward;
    Z sum = Z.ZERO;
    for (final Strip strip : strips.computeIfAbsent(Math.min(i, j) + 1, w -> strips(w, transpose, false))) {
      sum = sum.add(strip.count(Math.max(i, j) + 1));
    }
    return sum;
  }

  Z wideCount(final int i, final int j) {
    Z total = Z.ZERO;
    for (final Strip strip : strips(j + 1, false, true)) {
      total = total.add(strip.count(i + 1));
    }
    return total;
  }
}
