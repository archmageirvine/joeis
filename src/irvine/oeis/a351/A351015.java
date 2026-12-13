package irvine.oeis.a351;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a061.A061017;

/**
 * A351015 Smallest k such that the k-th composition in standard order has n distinct runs.
 * @author Gregory Morse
 */
public class A351015 extends Sequence0 {
  private final A061017 mCosts = new A061017();
  private int mN = -1;
  private int mLength = 0;

  // Minimum-length theorem and prefix criterion: Kadirbekov,
  // Distinct Runs in Standard-Order Compositions, https://github.com/SoDonik/a351015
  private static final class Prefix {
    private final int mCutoff;
    private final int mChoose;
    private final int mForced;
    private final int[] mOffsets;
    private final int[] mNeed;
    private final boolean[] mUsed;
    private int mForcedLeft;
    private int mOptionalLeft;

    private Prefix(final int cutoff, final int runs) {
      mCutoff = cutoff;
      mOffsets = new int[cutoff + 1];
      mNeed = new int[cutoff + 1];
      int types = 0;
      int forced = 0;
      for (int value = 1; value <= cutoff; ++value) {
        mOffsets[value] = types;
        types += cutoff / value;
        forced += (cutoff - 1) / value;
      }
      mUsed = new boolean[types];
      mForced = forced;
      mChoose = runs - forced;
    }

    private void use(final int value, final int length, final boolean add) {
      mUsed[mOffsets[value] + length - 1] = add;
      final int change = add ? -1 : 1;
      if (value * length == mCutoff) {
        mOptionalLeft += change;
      } else {
        mNeed[value] += change;
        mForcedLeft += change;
      }
    }

    private boolean unused(final int value, final int length) {
      return value <= mCutoff && length <= mCutoff / value && !mUsed[mOffsets[value] + length - 1];
    }

    private boolean canFinish(final int previous) {
      if (mOptionalLeft < 0) {
        return false;
      }
      final int total = mForcedLeft + mOptionalLeft;
      int available = 0;
      for (int value = 1; value <= mCutoff; ++value) {
        // Any label fits ceil(total/2) times, except the preceding
        // label, which cannot occupy the first position.
        final int limit = total / 2 + (value == previous ? 0 : total % 2);
        if (mNeed[value] > limit) {
          return false;
        }
        if (mNeed[value] < limit && mCutoff % value == 0 && unused(value, mCutoff / value)) {
          ++available;
        }
      }
      return available >= mOptionalLeft;
    }

    private boolean tryRun(final int value, final int minimumLength) {
      for (int length = minimumLength; length <= mCutoff / value; ++length) {
        if (unused(value, length)) {
          use(value, length, true);
          final boolean possible = canFinish(value);
          use(value, length, false);
          if (possible) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean feasible(final int[] parts, final int size) {
      Arrays.fill(mUsed, false);
      for (int value = 1; value <= mCutoff; ++value) {
        mNeed[value] = (mCutoff - 1) / value;
      }
      mForcedLeft = mForced;
      mOptionalLeft = mChoose;
      final int end = size - 1;
      final int unfinished = parts[end];
      final int previous = end == 0 ? 0 : parts[end - 1];
      int boundary = end;
      while (boundary > 0 && parts[boundary - 1] == previous) {
        --boundary;
      }
      for (int start = 0; start < boundary;) {
        int stop = start + 1;
        while (stop < boundary && parts[stop] == parts[start]) {
          ++stop;
        }
        if (!unused(parts[start], stop - start)) {
          return false;
        }
        use(parts[start], stop - start, true);
        start = stop;
      }
      // Only the last fixed run can absorb the unfinished part.
      if (previous >= unfinished && tryRun(previous, end - boundary + 1)) {
        return true;
      }
      if (previous != 0) {
        if (!unused(previous, end - boundary)) {
          return false;
        }
        use(previous, end - boundary, true);
      }
      for (int value = unfinished; value <= mCutoff; ++value) {
        if (value != previous && tryRun(value, 1)) {
          return true;
        }
      }
      return false;
    }
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    final int cutoff = mCosts.next().intValueExact();
    mLength = Math.addExact(mLength, cutoff);
    final Prefix oracle = new Prefix(cutoff, mN);
    final int[] parts = new int[mLength];
    int size = 1;
    parts[0] = 1;
    Z result = Z.ONE;
    // Fixed minimum width: prefer a zero whenever a completion exists.
    for (int bits = 1; bits < mLength; ++bits) {
      ++parts[size - 1];
      result = result.multiply2();
      if (!oracle.feasible(parts, size)) {
        --parts[size - 1];
        parts[size++] = 1;
        result = result.add(1);
      }
    }
    return result;
  }
}
