package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts triangular arrays in which each cell x has exactly x neighbors of color target[x].
 * @author Gregory Morse
 */
public class TriangularNeighborColorCountSequence extends Sequence1 {

  private static final int PACKED_WIDTH = Long.SIZE / 5;
  private static final int CELL_MASK = 31;
  private static final int NO_CELL = CELL_MASK;
  private final int[] mTarget;
  private final int[] mProfileColor;
  private final int[][] mOpenBelow;
  private final int[][] mFollowingColors;
  private final int[][] mOpenSteps;
  private final int[][] mBottomSteps;
  private final int[][] mTwoBottomSteps;
  private final int mUncheckedTwoBottomLimit;
  private final int mColors;
  private int mN = 0;
  private int mProfileWidth;
  private Profiles mProfiles = new Profiles(0);

  /**
   * Construct the sequence, starting with a triangle of side length one.
   * @param target color counted at each cell value, starting with zero
   */
  public TriangularNeighborColorCountSequence(final int... target) {
    this(false, target);
  }

  /**
   * Choose whether to close the last two rows together.
   * @param twoBottom use the two-row transfer on packed profiles
   * @param target color counted at each cell value
   */
  public TriangularNeighborColorCountSequence(final boolean twoBottom, final int... target) {
    if (target.length == 0 || target.length > 7) {
      throw new IllegalArgumentException("Expected one to seven cell values");
    }
    for (final int color : target) {
      if (color < 0 || color >= target.length) {
        throw new IllegalArgumentException("Target outside alphabet");
      }
    }
    mTarget = target.clone();
    mColors = (1 << mTarget.length) - 1;
    mProfileColor = new int[target.length];
    int observed = 0;
    for (final int color : target) {
      observed |= 1 << color;
    }
    for (int x = 0; x < target.length; ++x) {
      int representative = x;
      if ((observed & (1 << x)) == 0) {
        // Neither color can match a future demand, and their own demands
        // have the same target. They remain distinct in the row enumeration.
        for (int y = 0; y < x; ++y) {
          if ((observed & (1 << y)) == 0 && target[x] == target[y]) {
            representative = y;
            break;
          }
        }
      }
      mProfileColor[x] = representative;
    }
    mOpenBelow = new int[target.length + 1][target.length + 1];
    for (int l = -1; l < target.length; ++l) {
      for (int r = -1; r < target.length; ++r) {
        int mask = 0;
        // The lower cell can have two further lower neighbors, and
        // either one horizontal neighbor at an edge or two inside.
        final int remaining = l < 0 || r < 0 ? 3 : 4;
        for (int x = 0; x < target.length; ++x) {
          final int needed = x - (l == target[x] ? 1 : 0) - (r == target[x] ? 1 : 0);
          if (needed >= 0 && needed <= remaining) {
            mask |= 1 << x;
          }
        }
        mOpenBelow[l + 1][r + 1] = mask;
      }
    }
    mFollowingColors = new int[1 << 5][1 << mTarget.length];
    for (int mask = 1; mask <= mColors; ++mask) {
      mFollowingColors[NO_CELL][mask] = mask;
      for (int x = 0; x < mTarget.length; ++x) {
        final int bit = 1 << mTarget[x];
        final int others = mColors ^ bit;
        mFollowingColors[x][mask] = (mask & others) != 0 ? others : 0;
        mFollowingColors[x | 8][mask] = ((mask & bit) != 0 ? others : 0) | ((mask & others) != 0 ? bit : 0);
        mFollowingColors[x | 16][mask] = (mask & bit) != 0 ? bit : 0;
      }
    }
    mOpenSteps = steps(2);
    mBottomSteps = steps(0);
    mTwoBottomSteps = twoBottom ? twoBottomSteps() : null;
    int limit = 1;
    long possibilities = target.length;
    while (limit < PACKED_WIDTH + 2 && possibilities <= Long.MAX_VALUE / target.length / target.length) {
      possibilities *= (long) target.length * target.length;
      ++limit;
    }
    mUncheckedTwoBottomLimit = limit;
    mProfiles.mWords.add(0, 1, null);
  }

  private static int stepIndex(final int left, final int upperLeft, final int upperRight) {
    return (left << 10) | (upperLeft << 5) | upperRight;
  }

  private static int color(final int state) {
    return state == NO_CELL ? -1 : state & 7;
  }

  private boolean fits(final int state, final int x, final int y, final int open) {
    if (state == NO_CELL) {
      return true;
    }
    final int target = mTarget[color(state)];
    final int need = (state >>> 3) - (x == target ? 1 : 0) - (y == target ? 1 : 0);
    return need >= 0 && need <= open;
  }

  // A transition stores the new live cell, the finalized cell to its left,
  // and the locally possible colors in the next row below their common edge.
  private int[][] steps(final int below) {
    final int[][] table = new int[1 << 15][];
    final int[] choices = new int[mTarget.length];
    for (int left = 0; left <= NO_CELL; ++left) {
      final int l = color(left);
      if (l >= mTarget.length || (l >= 0 && left >>> 3 > below + 1)) {
        continue;
      }
      for (int aboveLeft = 0; aboveLeft <= NO_CELL; ++aboveLeft) {
        final int a = color(aboveLeft);
        if (a >= mTarget.length || (a >= 0 && aboveLeft >>> 3 > 2)) {
          continue;
        }
        for (int aboveRight = 0; aboveRight <= NO_CELL; ++aboveRight) {
          final int b = color(aboveRight);
          if (b >= mTarget.length || (b >= 0 && aboveRight >>> 3 > 2)) {
            continue;
          }
          int count = 0;
          for (int x = 0; x < mTarget.length; ++x) {
            final int t = mTarget[x];
            final int need = x - (a == t ? 1 : 0) - (b == t ? 1 : 0) - (l == t ? 1 : 0);
            if (need >= 0 && need <= below + (b < 0 ? 0 : 1)
              && fits(aboveLeft, l, x, 0) && fits(aboveRight, x, -1, 1) && fits(left, x, -1, below)) {
              int completed = NO_CELL;
              if (l >= 0) {
                final int remaining = (left >>> 3) - (x == mTarget[l] ? 1 : 0);
                completed = mProfileColor[l] | (remaining << 3);
              }
              choices[count++] = x | (need << 3) | (completed << 5) | (mOpenBelow[l + 1][x + 1] << 10);
            }
          }
          table[stepIndex(left, aboveLeft, aboveRight)] = Arrays.copyOf(choices, count);
        }
      }
    }
    return table;
  }

  private static int bottomIndex(final int bottom, final int leftMid, final int rightMid, final int needed) {
    return bottom | (needed << 5) | ((rightMid + 1) << 7) | ((leftMid + 1) << 10);
  }

  private int[][] twoBottomSteps() {
    final int[][] table = new int[1 << 13][];
    final int[] choices = new int[mTarget.length];
    for (int l = -1; l < mTarget.length; ++l) {
      for (int r = -1; r < mTarget.length; ++r) {
        for (int bottom = 0; bottom <= NO_CELL; ++bottom) {
          final int b = color(bottom);
          if (b >= mTarget.length) {
            continue;
          }
          for (int required = 0; required <= 2; ++required) {
            int count = 0;
            for (int x = 0; x < mTarget.length; ++x) {
              final int t = mTarget[x];
              final int need = x - (l == t ? 1 : 0) - (r == t ? 1 : 0) - (b == t ? 1 : 0);
              if (need >= 0 && need <= (r < 0 ? 0 : 1)
                && fits(bottom, x, -1, 0) && fits(l < 0 ? NO_CELL : l | (required << 3), b, x, 0)) {
                choices[count++] = x | (need << 3);
              }
            }
            table[bottomIndex(bottom, l, r, required)] = Arrays.copyOf(choices, count);
          }
        }
      }
    }
    return table;
  }

  private static final class PackedCounts {
    private long[] mKeys = new long[16];
    private long[] mCounts = new long[mKeys.length];
    private final Map<Long, Z> mLarge = new HashMap<>();
    private int mSize;

    private static int slot(final long key, final long[] keys, final long[] counts) {
      long h = key ^ (key >>> 33);
      h *= 0xff51afd7ed558ccdL;
      h ^= h >>> 33;
      h *= 0xc4ceb9fe1a85ec53L;
      final int mask = keys.length - 1;
      int p = (int) (h ^ (h >>> 33)) & mask;
      while (counts[p] != 0 && keys[p] != key) {
        p = (p + 1) & mask;
      }
      return p;
    }

    private void grow() {
      final long[] keys = new long[Math.multiplyExact(2, mKeys.length)];
      final long[] counts = new long[keys.length];
      for (int k = 0; k < mKeys.length; ++k) {
        if (mCounts[k] != 0) {
          final int p = slot(mKeys[k], keys, counts);
          keys[p] = mKeys[k];
          counts[p] = mCounts[k];
        }
      }
      mKeys = keys;
      mCounts = counts;
    }

    private void add(final long key, final long count, final Z large) {
      final int p = slot(key, mKeys, mCounts);
      final long old = mCounts[p];
      if (old == 0) {
        mKeys[p] = key;
        ++mSize;
      }
      if (count > 0 && old >= 0 && old <= Long.MAX_VALUE - count) {
        mCounts[p] = old + count;
      } else {
        final Z lhs = old < 0 ? mLarge.get(key) : Z.valueOf(old);
        mLarge.put(key, lhs.add(count < 0 ? large : Z.valueOf(count)));
        mCounts[p] = -1;
      }
      if (mSize >= mKeys.length - mKeys.length / 3) {
        grow();
      }
    }
  }

  private static final class Profiles {
    private final PackedCounts mWords;
    private final Map<String, Z> mWide;

    private Profiles(final int width) {
      mWords = width <= PACKED_WIDTH ? new PackedCounts() : null;
      mWide = mWords == null ? new HashMap<>() : null;
    }
  }

  private final class RowStep {
    private final int mWidth;
    private final int[] mAbove;
    private final int[] mProfile;
    private final Profiles mOut;
    private final boolean mPacked;
    private long mWeight;
    private Z mWeightLarge;
    private Z mSum = Z.ZERO;
    private long mCompletions;

    private RowStep(final int width, final Profiles out) {
      mWidth = width;
      mOut = out;
      mPacked = out != null && out.mWords != null;
      mAbove = new int[width + 1];
      mAbove[0] = NO_CELL;
      mAbove[width] = NO_CELL;
      mProfile = mPacked || out == null ? null : new int[width];
    }

    private void decodeWord(final long word) {
      long packed = word;
      for (int c = mWidth - 1; c > 0; --c) {
        mAbove[c] = (int) packed & CELL_MASK;
        packed >>>= 5;
      }
    }

    private String encodeWide() {
      int c = 0;
      while (c < mWidth / 2 && mProfile[c] == mProfile[mWidth - 1 - c]) {
        ++c;
      }
      final boolean reverse = mProfile[c] > mProfile[mWidth - 1 - c];
      final char[] chars = new char[mWidth];
      for (int k = 0; k < mWidth; ++k) {
        chars[k] = (char) mProfile[reverse ? mWidth - 1 - k : k];
      }
      return new String(chars);
    }

    private Z weight() {
      return mWeight < 0 ? mWeightLarge : Z.valueOf(mWeight);
    }

    private void flushCount() {
      if (mCompletions != 0) {
        mSum = mSum.add(weight().multiply(mCompletions));
        mCompletions = 0;
      }
    }

    private void finish(final int column, final int left) {
      final int[] transitions = mBottomSteps[stepIndex(left, mAbove[column], mAbove[column + 1])];
      if (column + 1 == mWidth) {
        if (mCompletions > Long.MAX_VALUE - transitions.length) {
          flushCount();
        }
        mCompletions += transitions.length;
      } else {
        for (final int step : transitions) {
          finish(column + 1, step & CELL_MASK);
        }
      }
    }

    private void extend(final int column, final int left, final int lower, final long forward, final long reverse) {
      final int[] transitions = mOpenSteps[stepIndex(left, mAbove[column], mAbove[column + 1])];
      for (final int step : transitions) {
        final int complete = (step >>> 5) & CELL_MASK;
        final int nextLower = mFollowingColors[complete][lower] & (step >>> 10);
        if (nextLower == 0) {
          continue;
        }
        long f = forward;
        long r = reverse;
        if (column > 0) {
          if (mPacked) {
            f = (f << 5) | complete;
            r |= (long) complete << (5 * (column - 1));
          } else {
            mProfile[column - 1] = complete;
          }
        }
        final int state = step & CELL_MASK;
        if (column + 1 < mWidth) {
          extend(column + 1, state, nextLower, f, r);
        } else {
          final int x = color(state);
          final int end = mProfileColor[x] | (state & ~7);
          if ((mFollowingColors[end][nextLower] & mOpenBelow[x + 1][0]) != 0) {
            if (mPacked) {
              // Reflection preserves the multiplicities of outgoing transitions.
              mOut.mWords.add(Math.min((f << 5) | end, r | ((long) end << (5 * column))), mWeight, mWeightLarge);
            } else {
              mProfile[column] = end;
              mOut.mWide.merge(encodeWide(), weight(), Z::add);
            }
          }
        }
      }
    }

    private void process() {
      if (mOut == null) {
        finish(0, NO_CELL);
        flushCount();
      } else {
        extend(0, NO_CELL, mColors, 0, 0);
      }
    }

    private Z run(final Profiles profiles) {
      if (profiles.mWords != null) {
        final PackedCounts words = profiles.mWords;
        for (int i = 0; i < words.mKeys.length; ++i) {
          final long count = words.mCounts[i];
          if (count != 0) {
            final long word = words.mKeys[i];
            decodeWord(word);
            mWeight = count;
            mWeightLarge = count < 0 ? words.mLarge.get(word) : null;
            process();
          }
        }
      } else {
        for (final Map.Entry<String, Z> entry : profiles.mWide.entrySet()) {
          final String wide = entry.getKey();
          for (int c = 1; c < mWidth; ++c) {
            mAbove[c] = wide.charAt(c - 1);
          }
          mWeight = -1;
          mWeightLarge = entry.getValue();
          process();
        }
      }
      return mSum;
    }
  }

  private final class TwoBottom {
    private final long[][] mCounts = new long[2][1 << 10];
    private final int[][] mActive = new int[2][1 << 10];
    private final int[] mAbove;
    private final boolean mChecked;

    private TwoBottom(final int width) {
      mAbove = new int[width + 1];
      mAbove[0] = NO_CELL;
      mAbove[width] = NO_CELL;
      mChecked = width + 1 > mUncheckedTwoBottomLimit;
    }

    private long run(final long word) {
      final int width = mAbove.length - 1;
      long packed = word;
      for (int c = width - 1; c > 0; --c) {
        mAbove[c] = (int) packed & CELL_MASK;
        packed >>>= 5;
      }
      int size = 1;
      mActive[0][0] = (1 << 10) - 1;
      mCounts[0][mActive[0][0]] = 1;
      int buffer = 0;
      for (int c = 0; c < width; ++c) {
        int nextSize = 0;
        final int out = 1 - buffer;
        final long[] inCounts = mCounts[buffer];
        final long[] outCounts = mCounts[out];
        for (int j = 0; j < size; ++j) {
          final int key = mActive[buffer][j];
          final long count = inCounts[key];
          inCounts[key] = 0;
          final int left = key >>> 5;
          final int bottom = key & CELL_MASK;
          final int[] transitions = mOpenSteps[stepIndex(left, mAbove[c], mAbove[c + 1])];
          for (final int step : transitions) {
            final int right = step & CELL_MASK;
            final int need = left == NO_CELL ? 0 : (step >>> 8) & 3;
            for (final int y : mTwoBottomSteps[bottomIndex(bottom, color(left), color(right), need)]) {
              final int k = (right << 5) | y;
              if (outCounts[k] == 0) {
                mActive[out][nextSize++] = k;
              }
              outCounts[k] = mChecked ? Math.addExact(outCounts[k], count) : outCounts[k] + count;
            }
          }
        }
        buffer = out;
        size = nextSize;
      }
      long result = 0;
      for (int j = 0; j < size; ++j) {
        final int key = mActive[buffer][j];
        final int left = key >>> 5;
        final int bottom = key & CELL_MASK;
        final int ways = mTwoBottomSteps[bottomIndex(bottom, color(left), -1, left >>> 3)].length;
        final long count = mCounts[buffer][key];
        result = mChecked ? Math.addExact(result, Math.multiplyExact(count, ways)) : result + count * ways;
        mCounts[buffer][key] = 0;
      }
      return result;
    }
  }

  private Z lastTwo() {
    final PackedCounts words = mProfiles.mWords;
    final TwoBottom bottom = new TwoBottom(mN - 1);
    long small = 0;
    Z result = Z.ZERO;
    for (int j = 0; j < words.mKeys.length; ++j) {
      final long count = words.mCounts[j];
      if (count != 0) {
        final long ways = bottom.run(words.mKeys[j]);
        if (ways != 0) {
          if (count > 0 && ways <= (Long.MAX_VALUE - small) / count) {
            small += ways * count;
          } else {
            result = result.add((count < 0 ? words.mLarge.get(words.mKeys[j]) : Z.valueOf(count)).multiply(ways));
          }
        }
      }
    }
    return result.add(small);
  }

  private void advanceTo(final int width) {
    while (mProfileWidth < width) {
      final Profiles next = new Profiles(++mProfileWidth);
      new RowStep(mProfileWidth, next).run(mProfiles);
      mProfiles = next;
    }
  }

  @Override
  public Z next() {
    ++mN;
    if (mTwoBottomSteps != null && mN >= 2 && mN <= PACKED_WIDTH + 2) {
      advanceTo(mN - 2);
      try {
        return lastTwo();
      } catch (final ArithmeticException e) {
        // A two-row subtotal exceeded long precision. The saved
        // profile is unchanged, so close one row at a time instead.
      }
    }
    advanceTo(mN - 1);
    return new RowStep(mN, null).run(mProfiles);
  }
}
