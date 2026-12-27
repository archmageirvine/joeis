package irvine.oeis.a243;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A243023 Consider a k-digit number m = d_(k)*10^(k-1) + d_(k-1)*10^(k-2) + ... + d_(2)*10 + d_(1). Sequence lists the numbers m that divide Sum_{i=1..k-1}{d_(i+1)^d(i)}+d(1)^d(k) (see example below).
 * @author Georg Fischer, Gregory Morse
 */
public class A243023 extends FiniteSequence {

  private static long weight(final long[][] powers, final int n, final int place, final int last) {
    long sum = powers[n % 10][last];
    for (int k = n, p = place; p > 1; k /= 10, p /= 10) {
      sum += powers[k / 10 % 10][k % 10];
    }
    return sum;
  }

  A243023(final boolean reverse) {
    super(1, FINITE, new Z[0]);
    final long[][] powers = new long[10][10];
    for (int d = 0; d < 10; ++d) {
      long power = 1;
      for (int e = 0; e < 10; ++e) {
        powers[reverse ? e : d][reverse ? d : e] = power;
        power *= d;
      }
    }
    // A weight containing 0^0 is negative and thus excluded.
    powers[0][0] = -10000000000L;
    final TreeSet<Long> solutions = new TreeSet<>();
    // For short numbers it is faster to test directly.
    for (int place = 1; place <= 1000000; place *= 10) {
      for (int n = place; n < 10 * place; ++n) {
        final long sum = weight(powers, n, place, n / place);
        if (sum > 0 && sum % n == 0) {
          solutions.add((long) n);
        }
      }
    }
    // For d >= 11, d*9^9 < 10^(d-1). For 8 to 10 digits fix the first
    // digit of each half and solve q*(hi+lo) = weight(hi) + weight(lo).
    for (int d = 8; d <= 10; ++d) {
      final int left = d == 8 ? 1000 : 10000;
      final int right = d == 10 ? 10000 : 1000;
      final long[] keys = new long[left];
      final long[] low = new long[right];
      for (int a = 1; a < 10; ++a) {
        final long start = 10L * right * left * a;
        for (int b = 0; b < 10; ++b) {
          final int base = b * right;
          for (int j = 0; j < right; ++j) {
            low[j] = weight(powers, base + j, right, a);
          }
          for (int q = 1; q * start <= d * powers[9][9]; ++q) {
            for (int i = 0; i < left; ++i) {
              final long x = start + 10L * right * i;
              keys[i] = (q * x - weight(powers, a * left + i, left, b)) * left + i;
            }
            Arrays.sort(keys);
            for (int j = 0; j < right; ++j) {
              final long key = (low[j] - (long) q * (base + j)) * left;
              int pos = Arrays.binarySearch(keys, key);
              if (pos < 0) {
                pos = -pos - 1;
              }
              while (pos < left && keys[pos] < key + left) {
                final long n = start + 10L * right * (keys[pos++] - key) + base + j;
                solutions.add(n);
              }
            }
          }
        }
      }
    }
    for (final long n : solutions) {
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A243023() {
    this(false);
  }
}
