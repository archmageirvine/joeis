package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.DivisorMeanPartitions.Mean;
import junit.framework.TestCase;

/**
 * Check the mean recurrences against direct finite subset and block enumeration.
 * @author Gregory Morse
 */
public class DivisorMeanPartitionsTest extends TestCase {

  private static List<Integer> parts(final int n) {
    final List<Integer> d = new ArrayList<>();
    for (int k = 1; k <= n; ++k) {
      if (n % k == 0) {
        d.add(k);
      }
    }
    return d;
  }

  public void testBisections() {
    for (int n = 1; n <= 120; ++n) {
      final List<Integer> d = parts(n);
      final int length = d.size();
      final int total = d.stream().mapToInt(Integer::intValue).sum();
      final int[] counts = new int[Mean.values().length];
      for (int bits = 1; bits < (1 << length) - 1; bits += 2) {
        final int k = Integer.bitCount(bits);
        int sum = 0;
        int reciprocal = 0;
        for (int j = 0; j < length; ++j) {
          if ((bits & (1 << j)) != 0) {
            sum += d.get(j);
            reciprocal += n / d.get(j);
          }
        }
        final int right = length - k;
        if (sum * length == k * total) {
          ++counts[Mean.EQUAL.ordinal()];
        }
        if (k >= 2 && right >= 2) {
          if (sum % k == 0 && (total - sum) % right == 0) {
            ++counts[Mean.ARITHMETIC.ordinal()];
          }
          if (n * k % reciprocal == 0 && n * right % (total - reciprocal) == 0) {
            ++counts[Mean.HARMONIC.ordinal()];
          }
        }
      }
      for (final Mean rule : Mean.values()) {
        assertEquals(Z.valueOf(counts[rule.ordinal()]), DivisorMeanPartitions.bisections(n, rule));
        assertEquals(counts[rule.ordinal()] != 0, DivisorMeanPartitions.hasBisection(n, rule));
      }
    }
  }

  private static long literal(final int n, final List<Integer> d, final int at, final int used, final int[] sums, final int[] sizes) {
    if (at == d.size()) {
      for (int i = 0; i < used; ++i) {
        if (sizes[i] < 2 || n * sizes[i] % sums[i] != 0) {
          return 0;
        }
      }
      return 1;
    }
    final int weight = n / d.get(at);
    long count = 0;
    for (int j = 0; j <= used; ++j) {
      ++sizes[j];
      sums[j] += weight;
      count += literal(n, d, at + 1, Math.max(used, j + 1), sums, sizes);
      sums[j] -= weight;
      --sizes[j];
    }
    return count;
  }

  public void testHarmonicPartitions() {
    for (int n = 1; n <= 41; ++n) {
      final List<Integer> d = parts(n);
      final long count = literal(n, d, 0, 0, new int[d.size()], new int[d.size()]);
      assertEquals(Z.valueOf(count), DivisorMeanPartitions.harmonicPartitions(n));
      assertEquals(count != 0, DivisorMeanPartitions.hasHarmonicPartition(n));
    }
  }
}
