package irvine.oeis;

import java.util.Arrays;
import java.util.function.LongUnaryOperator;

import irvine.math.z.Z;

/**
 * Least sum of four distinct like powers with a specified multiplicity.
 * @author Gregory Morse
 */
public final class LeastFourPowerSum {

  private LeastFourPowerSum() { }

  /**
   * Search in disjoint intervals between consecutive powers, retaining
   * only the sums in the current interval.
   * @param base strictly increasing positive bases indexed from 1
   * @param exponent common exponent
   * @param ways required number of representations
   * @return least such sum
   */
  public static Z least(final LongUnaryOperator base, final int exponent, final long ways) {
    long[] powers = new long[16];
    long[] sums = new long[1024];
    for (int n = 1; ; ++n) {
      if (n == powers.length) {
        powers = Arrays.copyOf(powers, 2 * n);
      }
      final long hi = Z.valueOf(base.applyAsLong(n)).pow(exponent).longValueExact();
      final long lo = powers[n - 1];
      powers[n] = hi;
      int size = 0;
      for (int i = n - 1; i >= 4 && powers[i] > lo / 4; --i) {
        for (int j = i - 1; j >= 3 && powers[j] > (lo - powers[i]) / 3; --j) {
          if (powers[j] >= hi - powers[i]) {
            continue;
          }
          final long pair = powers[i] + powers[j];
          for (int k = j - 1; k >= 2 && powers[k] > (lo - pair) / 2; --k) {
            if (powers[k] >= hi - pair) {
              continue;
            }
            final long triple = pair + powers[k];
            for (int h = k - 1; h > 0 && powers[h] > lo - triple; --h) {
              if (powers[h] <= hi - triple) {
                if (size == sums.length) {
                  sums = Arrays.copyOf(sums, 2 * size);
                }
                sums[size++] = triple + powers[h];
              }
            }
          }
        }
      }
      Arrays.sort(sums, 0, size);
      int start = 0;
      while (start < size) {
        int end = start + 1;
        while (end < size && sums[end] == sums[start]) {
          ++end;
        }
        if (end - start == ways) {
          return Z.valueOf(sums[start]);
        }
        start = end;
      }
    }
  }
}
