package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Multiset permutations avoiding a specified sequence of adjacent comparisons.
 * @author Gregory Morse
 */
public class MultisetStepAvoidance extends AbstractSequence {

  // Only the acceleration cache is bounded. An uncached state is still counted.
  private static final class Memo {
    private long[] mKeys = new long[1024];
    private Z[] mValues = new Z[mKeys.length];
    private int mSize;

    private int slot(final long key) {
      long h = key ^ (key >>> 33);
      h *= 0xff51afd7ed558ccdL;
      final int mask = mKeys.length - 1;
      int at = (int) (h ^ (h >>> 33)) & mask;
      while (mKeys[at] != 0 && mKeys[at] != key) {
        at = (at + 1) & mask;
      }
      return at;
    }

    private Z get(final long key) {
      return mValues[slot(key)];
    }

    private void put(final long key, final Z value) {
      if (3L * mSize >= 2L * mKeys.length) {
        if (mKeys.length == 1 << 23) {
          return;
        }
        final long[] keys = mKeys;
        final Z[] values = mValues;
        mKeys = new long[2 * keys.length];
        mValues = new Z[mKeys.length];
        for (int j = 0; j < keys.length; ++j) {
          if (keys[j] != 0) {
            final int at = slot(keys[j]);
            mKeys[at] = keys[j];
            mValues[at] = values[j];
          }
        }
      }
      final int at = slot(key);
      if (mKeys[at] == 0) {
        ++mSize;
        mKeys[at] = key;
      }
      mValues[at] = value;
    }
  }

  // Strictly monotone clusters are chains of distinct letters. The
  // coefficient is -1 at positive multiples of q, +1 one past those
  // multiples, and 0 elsewhere. A singleton also has coefficient +1.
  private static final class Histogram {
    private final int mCopies;
    private final int mPeriod;
    private final Map<String, Z> mMemo = new HashMap<>();

    private Histogram(final int copies, final int period) {
      mCopies = copies;
      mPeriod = period;
    }

    private Z choose(final int[] h, final int[] remaining, final int level, final int selected, final Z multiplicity) {
      if (level > mCopies) {
        final int r = selected % mPeriod;
        if (selected == 0 || r > 1) {
          return Z.ZERO;
        }
        final Z count = multiplicity.multiply(count(remaining));
        return r == 1 ? count : count.negate();
      }
      Z total = Z.ZERO;
      for (int take = 0; take <= h[level]; ++take) {
        remaining[level] -= take;
        if (level > 1) {
          remaining[level - 1] += take;
        }
        total = total.add(choose(h, remaining, level + 1, selected + take, multiplicity.multiply(Binomial.binomial(h[level], take))));
        if (level > 1) {
          remaining[level - 1] -= take;
        }
        remaining[level] += take;
      }
      return total;
    }

    private Z count(final int[] h) {
      final String key = Arrays.toString(h);
      final Z value = mMemo.get(key);
      if (value != null) {
        return value;
      }
      int active = 0;
      for (final int n : h) {
        active += n;
      }
      final Z result = active == 0 ? Z.ONE : choose(h, h.clone(), 1, 0, Z.ONE);
      mMemo.put(key, result);
      return result;
    }

    private Z compute(final int n) {
      final int[] histogram = new int[mCopies + 1];
      histogram[mCopies] = n;
      return count(histogram);
    }
  }

  private final int mCopies;
  private final int mBits;
  private final Z mMask;
  private final int[][] mNext;
  private final Memo mMemo;
  private final Map<Z, Z> mWideMemo = new HashMap<>();
  private final Histogram mMonotone;
  private final int mKeyBits;
  private final int mStateBits;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first alphabet size
   * @param copies number of copies of each letter
   * @param steps forbidden adjacent steps, using + for up and - for down
   */
  public MultisetStepAvoidance(final int offset, final int copies, final String steps) {
    super(offset);
    if (offset < 0 || copies < 1 || !steps.matches("[+-]+")) {
      throw new IllegalArgumentException();
    }
    mN = offset - 1;
    mCopies = copies;
    mBits = 32 - Integer.numberOfLeadingZeros(copies);
    mMask = Z.ONE.shiftLeft(mBits).subtract(1);
    mStateBits = 32 - Integer.numberOfLeadingZeros(steps.length() - 1);
    mKeyBits = mStateBits + 33;
    mMonotone = steps.indexOf('+') < 0 || steps.indexOf('-') < 0 ? new Histogram(copies, steps.length() + 1) : null;
    mMemo = mMonotone == null ? new Memo() : null;
    mNext = new int[steps.length()][3];
    for (int j = 0; j < steps.length(); ++j) {
      for (int sign = 0; sign < 3; ++sign) {
        final String text = steps.substring(0, j) + "-0+".charAt(sign);
        int k = text.length();
        while (!text.endsWith(steps.substring(0, k))) {
          --k;
        }
        mNext[j][sign] = k == steps.length() ? -1 : k;
      }
    }
  }

  private int transition(final int state, final int rank, final int last, final boolean present) {
    return mNext[state][rank < last ? 0 : rank == last && present ? 1 : 2];
  }

  private long remove(final long code, final int shift, final boolean kept) {
    return kept ? code - (1L << shift)
      : ((code >>> (shift + mBits)) << shift) | (code & ((1L << shift) - 1));
  }

  // Drop exhausted symbols from the rank list. Keep the last symbol
  // either as a rank in the list or as a gap between live symbols.
  private Z count(final long code, final int last, final boolean present, final int state) {
    if (code == 0) {
      return Z.ONE;
    }
    final long key = (code << (mStateBits + 6)) | ((long) last << (mStateBits + 1)) | (present ? 1L << mStateBits : 0L) | state;
    final Z cached = mMemo.get(key);
    if (cached != null) {
      return cached;
    }
    Z total = Z.ZERO;
    int rank = 0;
    final long mask = (1L << mBits) - 1;
    for (long digits = code; digits != 0; digits >>>= mBits, ++rank) {
      final int next = transition(state, rank, last, present);
      if (next >= 0) {
        final boolean kept = (digits & mask) > 1;
        total = total.add(count(remove(code, rank * mBits, kept), rank, kept, next));
      }
    }
    mMemo.put(key, total);
    return total;
  }

  private Z remove(final Z code, final long shift, final boolean kept) {
    final Z unit = Z.ONE.shiftLeft(shift);
    return kept ? code.subtract(unit) : code.shiftRight(shift + mBits).shiftLeft(shift).or(code.and(unit.subtract(1)));
  }

  private Z count(final Z code, final int last, final boolean present, final int state) {
    if (code.isZero()) {
      return Z.ONE;
    }
    final Z key = code.shiftLeft(mKeyBits).or(Z.valueOf(last).shiftLeft(mStateBits + 1)).or(Z.valueOf((present ? 1L << mStateBits : 0L) | state));
    final Z cached = mWideMemo.get(key);
    if (cached != null) {
      return cached;
    }
    Z total = Z.ZERO;
    int rank = 0;
    for (Z digits = code; !digits.isZero(); digits = digits.shiftRight(mBits), ++rank) {
      final int next = transition(state, rank, last, present);
      if (next >= 0) {
        final boolean kept = digits.and(mMask).compareTo(Z.ONE) > 0;
        total = total.add(count(remove(code, (long) rank * mBits, kept), rank, kept, next));
      }
    }
    if (mWideMemo.size() < 1000000) {
      mWideMemo.put(key, total);
    }
    return total;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (mMonotone != null) {
      return mMonotone.compute(n);
    }
    if (n == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    if (n <= 31 && (long) n * mBits + mStateBits + 6 <= Long.SIZE) {
      long code = 0;
      for (int j = 0; j < n; ++j) {
        code = (code << mBits) | mCopies;
      }
      for (int j = 0; j < n; ++j) {
        total = total.add(count(remove(code, j * mBits, mCopies > 1), j, mCopies > 1, 0));
      }
    } else {
      Z code = Z.ZERO;
      for (int j = 0; j < n; ++j) {
        code = code.shiftLeft(mBits).add(mCopies);
      }
      for (int j = 0; j < n; ++j) {
        total = total.add(count(remove(code, (long) j * mBits, mCopies > 1), j, mCopies > 1, 0));
      }
    }
    return total;
  }
}
