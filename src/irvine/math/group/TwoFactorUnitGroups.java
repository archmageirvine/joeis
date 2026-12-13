package irvine.math.group;

import java.util.BitSet;

import irvine.math.function.Functions;

/**
 * Counts of moduli with unit group isomorphic to C_2 x C_(2n).
 * @author Gregory Morse
 */
public final class TwoFactorUnitGroups {

  private TwoFactorUnitGroups() {
  }

  private static boolean powerOfThree(int n) {
    while (n > 1 && n % 3 == 0) {
      n /= 3;
    }
    return n == 1;
  }

  /**
   * Tabulate the counts up to a given index.
   * @param limit largest index
   * @return counts, starting with a zero at index zero
   */
  public static int[] counts(final int limit) {
    final BitSet composite = new BitSet(limit + 1);
    final int[] powers = new int[limit + 1];
    final long bound = 2L * limit + 1;
    // powers[t] counts odd prime powers with totient 2*t.
    for (int k = 1; k <= limit; ++k) {
      if (!composite.get(k)) {
        final long p = 2L * k + 1;
        if (p * p <= bound) {
          for (int j = (int) (p * p / 2); j <= limit; j += (int) p) {
            composite.set(j);
          }
        }
        for (long t = k; t <= limit; t *= p) {
          ++powers[(int) t];
        }
      }
    }
    final int[] result = powers.clone(); // Moduli 4*p^e.
    for (long n = 1; n <= limit; n *= 2) {
      ++result[(int) n]; // Moduli 8*n.
    }
    int size = 0;
    for (final int count : powers) {
      if (count != 0) {
        ++size;
      }
    }
    final int[] indices = new int[size];
    int pos = 0;
    for (int n = 1; n <= limit; ++n) {
      if (powers[n] != 0) {
        indices[pos++] = n;
      }
    }
    // The remaining moduli are p^e*q^f and twice these, with distinct p,q.
    for (int i = 0; i < size; ++i) {
      final int a = indices[i];
      final int upper = limit / a;
      if (upper <= a) {
        break;
      }
      for (int j = i + 1; j < size && indices[j] <= upper; ++j) {
        final int b = indices[j];
        if (Functions.GCD.i(a, b) == 1) {
          // A common underlying prime forces a=1 and that prime to be 3.
          final int samePrime = a == 1 && powerOfThree(b) ? 1 : 0;
          result[a * b] += 2 * (powers[a] * powers[b] - samePrime);
        }
      }
    }
    return result;
  }
}
