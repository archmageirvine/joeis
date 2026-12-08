package irvine.oeis.a336;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A336071 Number of inversion sequences avoiding the vincular pattern 1-01 (or 1-10).
 * @author Gregory Morse
 */
public class A336071 extends Sequence1 {

  private static final class Counts {
    private final int[] mStart;
    private final long[] mSmall;
    private final Map<Integer, Z> mLarge = new HashMap<>();

    Counts(final int subsets) {
      mStart = new int[subsets + 1];
      for (int mask = 0; mask < subsets; ++mask) {
        mStart[mask + 1] = Math.addExact(mStart[mask], 1 + Integer.bitCount(mask));
      }
      mSmall = new long[mStart[subsets]];
    }

    int subsets() {
      return mStart.length - 1;
    }

    private Z value(final int at) {
      return mSmall[at] >= 0 ? Z.valueOf(mSmall[at]) : mLarge.get(at);
    }

    private void set(final int at, final Z value) {
      if (value.bitLength() <= 63) {
        mSmall[at] = value.longValue();
      } else {
        mSmall[at] = -1;
        mLarge.put(at, value);
      }
    }

    private void copyNewMaximum(final int mask, final int oldAt, final Counts old) {
      final int start = mStart[mask];
      final int end = mStart[mask + 1];
      final long count = old.mSmall[oldAt];
      Arrays.fill(mSmall, start, end, count);
      if (count < 0) {
        final Z value = old.mLarge.get(oldAt);
        for (int k = start; k < end; ++k) {
          mLarge.put(k, value);
        }
      }
    }
  }

  private Counts mCounts = null;

  @Override
  public Z next() {
    if (mCounts == null) {
      mCounts = new Counts(1);
      mCounts.mSmall[0] = 1; // The prefix of length 1 is 0.
      return Z.ONE;
    }
    // The mask excludes 0, which is always present. In each row store
    // suffix sums over last entries in increasing order of their values.
    // An unused value x may follow any last entry; a used x may follow
    // only a last entry >= x, or it would terminate an occurrence of 1-01.
    final Counts old = mCounts;
    final int split = old.subsets();
    final Counts next = new Counts(Math.multiplyExact(2, split));
    long smallTotal = 0;
    Z wideTotal = Z.ZERO;
    for (int mask = 0; mask < split; ++mask) {
      int at = old.mStart[mask + 1] - 1;
      int dest = next.mStart[mask + 1] - 1;
      int bits = mask;
      long suffix = 0;
      Z wide = null;
      while (bits != 0) {
        final int top = Integer.highestOneBit(bits);
        final int without = old.mStart[mask ^ top];
        final long a = old.mSmall[at--];
        final long b = old.mSmall[without];
        if (wide == null && (a | b) >= 0 && a <= Long.MAX_VALUE - b && suffix <= Long.MAX_VALUE - a - b) {
          suffix += a + b;
          next.mSmall[dest--] = suffix;
        } else {
          wide = (wide == null ? Z.valueOf(suffix) : wide).add(old.value(at + 1)).add(old.value(without));
          next.set(dest--, wide);
        }
        bits ^= top;
      }
      final long zero = old.mSmall[at];
      if (wide == null && zero >= 0 && suffix <= Long.MAX_VALUE - zero) {
        next.mSmall[dest] = suffix + zero;
      } else {
        next.set(dest, (wide == null ? Z.valueOf(suffix) : wide).add(old.value(at)));
      }
      // The new upper bound has never been used: all its children
      // have that bound as their last entry.
      next.copyNewMaximum(mask + split, at, old);
      final long a = next.mSmall[dest];
      if ((a | zero) >= 0 && a <= Long.MAX_VALUE - zero && smallTotal <= Long.MAX_VALUE - a - zero) {
        smallTotal += a + zero;
      } else {
        wideTotal = wideTotal.add(smallTotal).add(next.value(dest)).add(old.value(at));
        smallTotal = 0;
      }
    }
    mCounts = next;
    return wideTotal.add(smallTotal);
  }
}
