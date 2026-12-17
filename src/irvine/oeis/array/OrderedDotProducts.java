package irvine.oeis.array;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Nondecreasing integer vectors with an ordered witness to a specified dot product.
 * @author Gregory Morse
 */
public class OrderedDotProducts extends UpperLeftTriangle {

  /** Restriction on the second vector. */
  public enum Order {
    /** Nondecreasing. */
    INCREASING,
    /** Nonincreasing. */
    DECREASING,
    /** Nondecreasing and lexicographically at least the first vector. */
    LEXICOGRAPHIC
  }

  private final Order mOrder;
  private int mBound;
  private int[] mX;
  private int[] mLength;
  private long[] mSum;
  private long[] mPositive;

  /**
   * Construct the array by antidiagonals.
   * @param order second vector restriction
   */
  public OrderedDotProducts(final Order order) {
    super(1, 1, 1, -1);
    hasRAM(true);
    mOrder = order;
  }

  // Solve x*u + y*v = target with min <= u <= v <= k. After making
  // y positive, v >= u gives (x+y)*u <= target and v <= k gives
  // x*u >= target-k*y. Only one residue class of u remains to check.
  private boolean pair(final int min, final long target, final boolean equal) {
    final int sign = mX[0] < 0 ? -1 : 1;
    final long x = sign * (long) mX[1];
    final long y = Math.abs(mX[0]);
    final long t = sign * target;
    long lo = min;
    long hi = mBound;
    if (equal && lo == mX[1]) {
      if (witness(0, min, target - x * x, true)) {
        return true;
      }
      ++lo;
    }
    if (y == 0) {
      return t % x == 0 && lo <= t / x && t / x <= hi;
    }
    if (x + y > 0) {
      hi = Math.min(hi, Math.floorDiv(t, x + y));
    } else if (x + y < 0) {
      lo = Math.max(lo, -Math.floorDiv(-t, x + y));
    } else if (t < 0) {
      return false;
    }
    if (x > 0) {
      lo = Math.max(lo, -Math.floorDiv(mBound * y - t, x));
    } else if (x < 0) {
      hi = Math.min(hi, Math.floorDiv(t - mBound * y, x));
    } else if (t > mBound * y) {
      return false;
    }
    final long d = Functions.GCD.l(Math.abs(x), y);
    if (lo > hi || t % d != 0) {
      return false;
    }
    final long mod = y / d;
    if (hi - lo >= mod - 1) {
      return true;
    }
    final long residue = LongUtils.modInverse(x / d, mod) * (t / d % mod);
    return Math.floorMod(residue - lo, mod) <= hi - lo;
  }

  private boolean witness(final int j, final int low, final long target, final boolean equal) {
    final int x = mX[j];
    final int min = equal ? Math.max(low, x) : low;
    // The minimum is attained by a constant suffix, the maximum by
    // switching from min to the upper bound at the first positive x.
    if (target < Math.min(min * mSum[j], mBound * mSum[j])
      || target > min * (mSum[j] - mPositive[j]) + mBound * mPositive[j]) {
      return false;
    }
    final int len = mLength[j];
    if (j == 0) {
      return x == 0 || target % x == 0;
    }
    if (j == 1 && len == 1 && mLength[0] == 1) {
      return pair(min, target, equal);
    }
    // For a block of equal x's only the sum of the corresponding y's
    // matters. Balancing the y's minimizes their last value and leaves
    // the most freedom for the next block.
    final long start = (long) min * len;
    final long end = (long) mBound * len;
    for (long sum = start; sum <= end; ++sum) {
      final long rest = target - x * sum;
      final int next = (int) -Math.floorDiv(-sum, len);
      if (x > 0 && rest < next * mSum[j - 1]) {
        break;
      }
      if (x < 0 && rest > next * (mSum[j - 1] - mPositive[j - 1]) + mBound * mPositive[j - 1]) {
        break;
      }
      final boolean tie = equal && sum == (long) x * len;
      if (witness(j - 1, next, rest, tie)) {
        return true;
      }
      if (x == 0 && !tie) {
        break;
      }
    }
    return false;
  }

  // Form the first vector from right to left, one constant block at a time.
  private Z count(final int j, final int left, final int max) {
    final long suffix = j == 0 ? 0 : mSum[j - 1];
    final long positive = j == 0 ? 0 : mPositive[j - 1];
    Z total = Z.ZERO;
    for (int x = -mBound; x <= max; ++x) {
      mX[j] = x;
      for (int len = x == -mBound ? left : 1; len <= left; ++len) {
        mLength[j] = len;
        final long block = (long) len * x;
        mSum[j] = suffix + block;
        mPositive[j] = positive + Math.max(0, block);
        if (len < left) {
          total = total.add(count(j + 1, left - len, x - 1));
        } else if (witness(j, -mBound, mOrder == Order.DECREASING ? -mX.length : mX.length, mOrder == Order.LEXICOGRAPHIC)) {
          total = total.add(1);
        }
      }
    }
    return total;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // All partial dot products and residuals fit in a long.
    Math.multiplyExact((long) n * k, k + 1L);
    mBound = k;
    mX = new int[n];
    mLength = new int[n];
    mSum = new long[n];
    mPositive = new long[n];
    return count(0, n, k);
  }
}
