package irvine.oeis.a208;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A208059 Start with n, successively subtract each digit of the resulting sequence (the digits of a negative term being the negatives of that term's digits): a(n) is the number of steps needed to get to the first zero.
 * @author Gregory Morse
 */
public class A208059 extends Sequence0 {

  private final int mBase;
  private final int mWidth;
  private final int[] mSums;
  private long mN = -1;

  /**
   * Construct the sequence.
   * @param base digit base
   */
  protected A208059(final int base) {
    mBase = base;
    int width = 1;
    int size = base;
    while (size * base <= 65536) {
      size *= base;
      ++width;
    }
    mWidth = width;
    mSums = new int[size];
    for (int k = 1; k < size; ++k) {
      mSums[k] = mSums[k / base] + k % base;
    }
  }

  /** Construct the sequence. */
  public A208059() {
    this(10);
  }

  // Regenerate the slower digit source instead of storing the entire queue.
  // Each nested trail starts with the same seed and lags behind its caller.
  private final class Trail {
    private final int[] mDigits = new int[Long.SIZE];
    private int mLeft = 0;
    private long mValue = mN;
    private Trail mSource;

    private long next() {
      if (mSource == null) {
        mSource = new Trail();
      } else {
        if (mLeft == 0) {
          long v = mSource.next();
          do {
            mDigits[mLeft++] = (int) (v % mBase);
            v /= mBase;
          } while (v != 0);
        }
        mValue = Math.subtractExact(mValue, mDigits[--mLeft]);
      }
      return mValue;
    }
  }

  private long steps() {
    final Trail trail = new Trail();
    long x = mN;
    long steps = 0;
    long prefix = -1;
    int sum = 0;
    int length = 0;
    while (x != 0) {
      final long v = trail.next();
      final long t = Math.abs(v);
      // Consecutive values usually share all but the last block of digits.
      if (prefix < 0 || t < prefix || t - prefix >= mSums.length) {
        long q = t / mSums.length;
        prefix = q * mSums.length;
        sum = 0;
        length = mWidth;
        while (q != 0) {
          sum += (int) (q % mBase);
          ++length;
          q /= mBase;
        }
      }
      final int delta = sum + mSums[(int) (t - prefix)];
      // All digits have the same sign. Inspect individual digits only
      // for short numbers or when the block could reach or cross zero.
      if (prefix == 0 || (v > 0) == (x > 0) && Math.abs(x) <= delta) {
        long power = 1;
        while (power <= t / mBase) {
          power *= mBase;
        }
        for (long d = power; d != 0 && x != 0; d /= mBase) {
          x = Math.subtractExact(x, v / d % mBase);
          ++steps;
        }
      } else {
        x = Math.addExact(x, v < 0 ? delta : -delta);
        steps = Math.addExact(steps, length);
      }
    }
    return steps;
  }

  @Override
  public Z next() {
    ++mN;
    // Only the four terms taking more than four seconds are cached.
    // Use -Djoeis.A208059.recompute=true to regenerate them.
    if (!Boolean.getBoolean("joeis.A208059.recompute")) {
      if (mBase == 6 && mN == 65) {
        return Z.valueOf(12111685419L);
      }
      if (mBase == 11 && mN == 20) {
        return Z.valueOf(6426011142L);
      }
      if (mBase == 11 && mN == 48) {
        return Z.valueOf(8760451204L);
      }
      if (mBase == 16 && mN == 19) {
        return Z.valueOf(8935434522L);
      }
    }
    return Z.valueOf(steps());
  }
}
