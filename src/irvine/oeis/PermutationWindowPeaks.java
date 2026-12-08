package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts permutations with a prescribed number of peaks in their window sums.
 * @author Gregory Morse
 */
public final class PermutationWindowPeaks {

  private PermutationWindowPeaks() {
  }

  private static void add(final Z[] states, final int index, final Z count) {
    states[index] = states[index] == null ? count : states[index].add(count);
  }

  /**
   * Count permutations by the number of local maxima in the sequence of window sums.
   * A sum at an end needs to exceed only its one neighbor, if any.
   * @param n permutation length
   * @param window window length
   * @param peaks number of maxima
   * @return the number of permutations
   */
  public static Z count(final int n, final int window, final int peaks) {
    if (n < window) {
      return peaks == 0 ? Functions.FACTORIAL.z(n) : Z.ZERO;
    }
    if (peaks == 0 || peaks > (n - window + 2) / 2) {
      return Z.ZERO;
    }
    // Consecutive sums compare the two entries at distance window. Within
    // each residue class, track only the last entry's rank in its prefix.
    // The rank choices at successive insertions encode a permutation uniquely.
    final int stride = 2 * (peaks + 1);
    Z[] states = new Z[stride];
    states[1] = Z.ONE; // The initial comparison is up from a virtual endpoint.
    for (int i = window; i < n; ++i) {
      final int radix = i / window;
      int scale = 1;
      for (int k = 0; k < i % window; ++k) {
        scale = Math.multiplyExact(scale, radix + 1);
      }
      final int block = Math.multiplyExact(scale, radix);
      final int newBlock = Math.multiplyExact(scale, radix + 1);
      final Z[] next = new Z[Math.multiplyExact(states.length / radix, radix + 1)];
      for (int j = 0; j < states.length; ++j) {
        if (states[j] != null) {
          final int code = j / stride;
          final int rank = code / scale % radix;
          final int base = (code / block) * newBlock + code % scale;
          final int statistic = j % stride;
          for (int k = 0; k <= radix; ++k) {
            final boolean up = k > rank;
            final int newPeaks = statistic / 2 + ((statistic & 1) != 0 && !up ? 1 : 0);
            if (newPeaks <= peaks) {
              add(next, (base + k * scale) * stride + 2 * newPeaks + (up ? 1 : 0), states[j]);
            }
          }
        }
      }
      states = next;
    }
    Z count = Z.ZERO;
    for (int j = 2 * peaks - 1; j < states.length; j += stride) {
      // The final comparison is down to a virtual endpoint.
      if (states[j] != null) {
        count = count.add(states[j]);
      }
      if (states[j + 1] != null) {
        count = count.add(states[j + 1]);
      }
    }
    // Choose the distinct labels for each of the residue-class orders.
    int left = n;
    for (int i = 0; i < window; ++i) {
      final int length = (n - 1 - i) / window + 1;
      count = count.multiply(Binomial.binomial(left, length));
      left -= length;
    }
    return count;
  }
}
