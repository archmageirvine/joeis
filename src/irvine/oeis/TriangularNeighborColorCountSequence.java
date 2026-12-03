package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts triangular arrays in which each cell x has exactly x neighbors of color target[x].
 * @author Gregory Morse
 */
public class TriangularNeighborColorCountSequence extends Sequence1 {

  private static final int PACKED_WIDTH = Long.SIZE / 5;
  private final int[] mTarget;
  private final int[] mProfileColor;
  private final int[][] mOpenBelow;
  private final int mColors;
  private int mN = 0;
  private Profiles mProfiles = new Profiles(0);

  /**
   * Construct the sequence, starting with a triangle of side length one.
   * @param target color counted at each cell value, starting with zero
   */
  public TriangularNeighborColorCountSequence(final int... target) {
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
    mProfiles.mWords.add(0, 1, null);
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
    private final int mBelow; // two lower neighbors, or none at the last row
    private final int[] mAbove;
    private final int[] mAboveTarget;
    private final int[] mAboveNeed;
    private final int[] mRow;
    private final int[] mNeed;
    private final int[] mProfile;
    private final Profiles mOut;
    private long mWeight;
    private Z mWeightLarge;
    private Z mSum = Z.ZERO;
    private long mCompletions;

    private RowStep(final int width, final Profiles out) {
      mWidth = width;
      mOut = out;
      mBelow = out == null ? 0 : 2;
      mAbove = new int[width - 1];
      mAboveTarget = new int[width - 1];
      mAboveNeed = new int[width - 1];
      mRow = new int[width];
      mNeed = new int[width];
      mProfile = new int[width];
    }

    private void readCell(final int column, final int state) {
      final int color = state & 7;
      mAbove[column] = color;
      mAboveTarget[column] = mTarget[color];
      mAboveNeed[column] = state >>> 3;
    }

    private void decodeWord(final long word) {
      long packed = word;
      for (int c = mWidth - 2; c >= 0; --c) {
        readCell(c, (int) (packed & 31));
        packed >>>= 5;
      }
    }

    private long encodeWord() {
      // Reflection preserves both the rule and the multiplicities of outgoing transitions.
      long forward = 0;
      long reverse = 0;
      for (int c = 0; c < mWidth; ++c) {
        forward = (forward << 5) | mProfile[c];
        reverse |= (long) mProfile[c] << (5 * c);
      }
      return Math.min(forward, reverse);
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

    private int lowerColors(final int allowed, final int target, final int need) {
      final int bit = 1 << target;
      final int others = mColors ^ bit;
      final boolean mayMatch = (allowed & bit) != 0;
      final boolean mayMiss = (allowed & others) != 0;
      switch (need) {
        case 0:
          return mayMiss ? others : 0;
        case 1:
          return (mayMatch ? others : 0) | (mayMiss ? bit : 0);
        default:
          return mayMatch ? bit : 0;
      }
    }

    private void complete(final int color, final int need, final int lower) {
      if (mOut == null) {
        if (++mCompletions == Long.MAX_VALUE) {
          flushCount();
        }
      } else if ((lowerColors(lower, mTarget[color], need) & mOpenBelow[color + 1][0]) != 0) {
        mProfile[mWidth - 1] = mProfileColor[color] | (need << 3);
        if (mOut.mWords != null) {
          mOut.mWords.add(encodeWord(), mWeight, mWeightLarge);
        } else {
          mOut.mWide.merge(encodeWide(), weight(), Z::add);
        }
      }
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

    private void extend(final int column, final int lower) {
      final boolean hasLeft = column > 0;
      final boolean hasRight = column + 1 < mWidth;
      final int left = hasLeft ? mRow[column - 1] : -1;
      final int aboveLeft = hasLeft ? mAbove[column - 1] : -1;
      final int aboveRight = hasRight ? mAbove[column] : -1;
      int mask = mColors;
      int leftTarget = -1;
      int leftNeed = 0;
      if (hasLeft) {
        final int want = mAboveTarget[column - 1];
        final int required = mAboveNeed[column - 1] - (left == want ? 1 : 0);
        if (required == 1) {
          mask &= 1 << want;
        } else if (required == 0) {
          mask &= ~(1 << want);
        } else {
          return;
        }

        leftTarget = mTarget[left];
        leftNeed = mNeed[column - 1];
        if (leftNeed == 0) {
          mask &= ~(1 << leftTarget);
        } else if (leftNeed > mBelow) {
          mask &= 1 << leftTarget;
        }
      }
      if (hasRight) {
        final int wantedBit = 1 << mAboveTarget[column];
        if (mAboveNeed[column] == 0) {
          mask &= ~wantedBit;
        } else if (mAboveNeed[column] == 2) {
          mask &= wantedBit;
        }
      }

      final int limit = mBelow + (hasRight ? 1 : 0);
      while (mask != 0) {
        final int x = Integer.numberOfTrailingZeros(mask);
        mask &= mask - 1;
        final int want = mTarget[x];
        final int need = x - (aboveLeft == want ? 1 : 0) - (aboveRight == want ? 1 : 0) - (left == want ? 1 : 0);
        if (need >= 0 && need <= limit) {
          int nextLower = lower;
          if (mOut != null) {
            if (hasLeft) {
              final int remaining = leftNeed - (x == leftTarget ? 1 : 0);
              // The possible colors in the next row form a chain of
              // overlapping pairs. A failed chain cannot extend.
              nextLower = lowerColors(lower, leftTarget, remaining);
              mProfile[column - 1] = mProfileColor[left] | (remaining << 3);
            }
            nextLower &= mOpenBelow[left + 1][x + 1];
            if (nextLower == 0) {
              continue;
            }
          }
          if (hasRight) {
            mRow[column] = x;
            mNeed[column] = need;
            extend(column + 1, nextLower);
          } else {
            complete(x, need, nextLower);
          }
        }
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
            extend(0, mColors);
            flushCount();
          }
        }
      } else {
        for (final Map.Entry<String, Z> entry : profiles.mWide.entrySet()) {
          final String wide = entry.getKey();
          for (int c = 0; c < mWidth - 1; ++c) {
            readCell(c, wide.charAt(c));
          }
          mWeight = -1;
          mWeightLarge = entry.getValue();
          extend(0, mColors);
          flushCount();
        }
      }
      return mSum;
    }
  }

  @Override
  public Z next() {
    // At side n, retain the first n-1 rows for reuse on the next call.
    if (++mN > 1) {
      final Profiles next = new Profiles(mN - 1);
      new RowStep(mN - 1, next).run(mProfiles);
      mProfiles = next;
    }
    return new RowStep(mN, null).run(mProfiles);
  }
}
