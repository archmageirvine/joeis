package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts antichains whose member subsets all have the same sum.
 * @author Gregory Morse
 */
public class EqualSumAntichains extends Sequence0 {

  private final boolean mCover;
  private final boolean mAllowSingletons;
  private int mN = -1;

  /**
   * Construct a sequence.
   * @param cover require all vertices to occur
   * @param allowSingletons allow singleton and empty edges
   */
  protected EqualSumAntichains(final boolean cover, final boolean allowSingletons) {
    mCover = cover;
    mAllowSingletons = allowSingletons;
  }

  private void accumulate(final int n, final int sum, final int sign, final boolean[] selected,
                          final int[] coefficients, final long[] histogram) {
    if (n == 0) {
      for (int k = mAllowSingletons ? 0 : 1; k <= sum; ++k) {
        final int count = coefficients[k] - (!mAllowSingletons && k < selected.length && selected[k] ? 1 : 0);
        if (count > 0) {
          histogram[count] += sign;
        }
      }
      return;
    }
    if (mCover) {
      accumulate(n - 1, sum, -sign, selected, coefficients, histogram);
    }
    for (int k = sum; k >= 0; --k) {
      coefficients[k + n] += coefficients[k];
    }
    selected[n] = true;
    accumulate(n - 1, sum + n, sign, selected, coefficients, histogram);
    selected[n] = false;
    for (int k = 0; k <= sum; ++k) {
      coefficients[k + n] -= coefficients[k];
    }
  }

  @Override
  public Z next() {
    final int n = ++mN;
    final int sum = Math.toIntExact((long) n * (n + 1) / 2);
    final int[] coefficients = new int[sum + 1];
    coefficients[0] = 1;
    int total = 0;
    int max = 1;
    for (int k = 1; k <= n; ++k) {
      for (int j = total; j >= 0; --j) {
        coefficients[j + k] = Math.addExact(coefficients[j + k], coefficients[j]);
        max = Math.max(max, coefficients[j + k]);
      }
      total += k;
    }
    final long[] histogram = new long[max + 1];
    Arrays.fill(coefficients, 1, coefficients.length, 0);
    // Equal sums preclude proper containment. Inclusion-exclusion enforces coverage.
    accumulate(n, 0, 1, new boolean[n + 1], coefficients, histogram);
    Z result = !mCover || n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= max; ++k) {
      if (histogram[k] != 0) {
        result = result.add(Z.ONE.shiftLeft(k).subtract(1).multiply(histogram[k]));
      }
    }
    return result;
  }
}
