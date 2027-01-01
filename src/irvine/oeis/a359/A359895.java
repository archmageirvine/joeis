package irvine.oeis.a359;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A359895 Number of odd-length integer partitions of n whose parts have the same mean as median.
 * @author Gregory Morse
 */
public class A359895 extends Sequence0 {

  private final boolean mStrict;
  private int mN = -1;

  protected A359895(final boolean strict) {
    mStrict = strict;
  }

  /** Construct the sequence. */
  public A359895() {
    this(false);
  }

  private Z count(final int r, final int median) {
    // Match the total deficit below the median with the excess above it.
    // In the strict case remove the same staircase from both sides.
    final int width = median - 1 - (mStrict ? r : 0);
    if (width < 0) {
      return Z.ZERO;
    }
    final int size = r * (median - 1) - (mStrict ? (int) ((long) r * (r + 1) / 2) : 0);
    final Z[] upper = new Z[size + 1];
    Arrays.fill(upper, Z.ZERO);
    upper[0] = Z.ONE;
    for (int k = 1; k <= Math.min(r, size); ++k) {
      for (int j = k; j <= size; ++j) {
        upper[j] = upper[j].add(upper[j - k]);
      }
    }
    // Only the deficits are bounded: multiply by the numerator
    // of the Gaussian binomial for an r by width rectangle.
    final Z[] lower = upper.clone();
    for (int k = width + 1; k <= Math.min(width + r, size); ++k) {
      for (int j = size; j >= k; --j) {
        lower[j] = lower[j].subtract(lower[j - k]);
      }
    }
    Z sum = Z.ZERO;
    for (int j = 0; j <= size; ++j) {
      sum = sum.add(lower[j].multiply(upper[j]));
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; k += 2) {
      if (mN % k == 0) {
        sum = sum.add(count(k / 2, mN / k));
      }
    }
    return sum;
  }
}
