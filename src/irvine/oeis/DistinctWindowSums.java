package irvine.oeis;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Permutations with distinct sums of consecutive windows.
 * @author Gregory Morse
 */
public class DistinctWindowSums extends Sequence1 {

  private static final class DirectCount {
    private final int mWidth;
    private final Z[] mValues;
    private final Z[] mPath;
    private final boolean[] mUsed;
    private final Set<Z> mSums = new HashSet<>();

    private DirectCount(final Z[] values, final int width) {
      mWidth = width;
      mValues = values;
      mPath = new Z[values.length];
      mUsed = new boolean[values.length];
    }

    private Z count(final int n, final Z sum) {
      if (n == mValues.length) {
        return Z.ONE;
      }
      Z total = Z.ZERO;
      for (int k = 0; k < mValues.length; ++k) {
        if (!mUsed[k] && (k == 0 || !mValues[k].equals(mValues[k - 1]) || mUsed[k - 1])) {
          final Z next = sum.add(mValues[k]).subtract(n >= mWidth ? mPath[n - mWidth] : Z.ZERO);
          if (n < mWidth - 1 || mSums.add(next)) {
            mPath[n] = mValues[k];
            mUsed[k] = true;
            total = total.add(count(n + 1, next));
            mUsed[k] = false;
            if (n >= mWidth - 1) {
              mSums.remove(next);
            }
          }
        }
      }
      return total;
    }
  }

  private static Z factorial(final int n) {
    return n <= 16 ? Z.valueOf(DistinctWindowCore.factorial(n)) : Functions.FACTORIAL.z(n);
  }

  /**
   * Count distinct numerical permutations of the multiset.
   * @param input multiset
   * @param width window length
   * @return count
   */
  public static Z count(final Z[] input, final int width) {
    if (width <= 0) {
      throw new IllegalArgumentException("Positive window length required");
    }
    final Z[] values = input.clone();
    Arrays.sort(values);
    final int n = values.length;
    Z multiplicity = Z.ONE;
    long equalPairs = 0;
    for (int k = 0; k < n;) {
      int end = k + 1;
      while (end < n && values[end].equals(values[k])) {
        ++end;
      }
      final int size = end - k;
      equalPairs += (long) size * (size - 1);
      if (size > 1) {
        multiplicity = multiplicity.multiply(factorial(size));
      }
      k = end;
    }
    if (width >= n) {
      return factorial(n).divide(multiplicity);
    }
    final int pairs = n - width;
    if (pairs == 1) {
      return factorial(n - 2).multiply((long) n * (n - 1) - equalPairs).divide(multiplicity);
    }
    if (equalPairs == 0 && n <= 16 && pairs <= n / 2 && values[n - 1].subtract(values[0]).compareTo(Z.valueOf(255)) <= 0) {
      final int[] digits = new int[n];
      for (int k = 0; k < n; ++k) {
        digits[k] = values[k].subtract(values[0]).intValueExact();
      }
      // Consecutive windows differ by an entering digit minus a leaving digit.
      // When these pairs are disjoint, the middle digits can be ordered freely.
      return DistinctWindowCore.count(digits, pairs);
    }
    return new DirectCount(values, width).count(0, Z.ZERO);
  }

  private final int mWidth;
  private final IntFunction<Z> mValues;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param width window length
   * @param values successive multiset entries
   */
  public DistinctWindowSums(final int width, final IntFunction<Z> values) {
    mWidth = width;
    mValues = values;
  }

  @Override
  public Z next() {
    final Z[] values = new Z[++mN];
    for (int k = 0; k < values.length; ++k) {
      values[k] = mValues.apply(k);
    }
    return count(values, mWidth);
  }
}
