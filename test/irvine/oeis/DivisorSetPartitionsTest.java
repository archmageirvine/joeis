package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the shared divisor split routines against explicit partitions.
 * @author Gregory Morse
 */
public class DivisorSetPartitionsTest extends TestCase {

  private static List<Integer> divisors(final int n) {
    final List<Integer> values = new ArrayList<>();
    for (int k = 1; k <= n; ++k) {
      if (n % k == 0) {
        values.add(k);
      }
    }
    return values;
  }

  public void testSplits() {
    for (int n = 1; n <= 120; ++n) {
      final List<Integer> d = divisors(n);
      final int total = d.stream().mapToInt(Integer::intValue).sum();
      final int len = d.size();
      int coprime = 0;
      int deficiencies = 0;
      boolean reciprocal = false;
      boolean squares = false;
      boolean products = false;
      boolean cardinalProducts = false;
      for (int bits = 1; bits < 1 << len; bits += 2) {
        int s = 0;
        Z p = Z.ONE;
        Z q = Z.ONE;
        boolean separated = true;
        for (int j = 0; j < len; ++j) {
          final boolean take = (bits & (1 << j)) != 0;
          if (take) {
            s += d.get(j);
            p = p.multiply(d.get(j));
          } else {
            q = q.multiply(d.get(j));
          }
          separated &= take != ((bits & (1 << (len - 1 - j))) != 0);
        }
        coprime += Functions.GCD.i(s, total - s) == 1 ? 1 : 0;
        deficiencies += Functions.GCD.i(Math.abs(n - s), Math.abs(n - (total - s))) == 1 ? 1 : 0;
        reciprocal |= separated && s * 2 == total;
        squares |= Z.valueOf(s).isSquare() && Z.valueOf(total - s).isSquare();
        products |= p.equals(q);
        cardinalProducts |= p.equals(q) && 2 * Integer.bitCount(bits) == len;
      }
      assertEquals(Z.valueOf(coprime), DivisorSetPartitions.coprime(n, false));
      assertEquals(Z.valueOf(deficiencies), DivisorSetPartitions.coprime(n, true));
      assertEquals(reciprocal, DivisorSetPartitions.reciprocalPairs(n, false));
      assertEquals(squares, DivisorSetPartitions.squareSums(n));
      assertEquals(products, DivisorSetPartitions.equalProducts(n, false));
      assertEquals(cardinalProducts, DivisorSetPartitions.equalProducts(n, true));
    }
  }

  private static boolean assign(final List<Integer> parts, final int k, final int[] bins) {
    if (k < 0) {
      return true;
    }
    final int d = parts.get(k);
    for (int j = 0; j < bins.length; ++j) {
      if (bins[j] >= d) {
        bins[j] -= d;
        final boolean found = assign(parts, k - 1, bins);
        bins[j] += d;
        if (found) {
          return true;
        }
      }
    }
    return false;
  }

  public void testLayers() {
    for (int n = 1; n <= 150; ++n) {
      final List<Integer> d = divisors(n);
      final int total = d.stream().mapToInt(Integer::intValue).sum();
      for (int k = 2; k <= 4; ++k) {
        final int[] bins = new int[k];
        Arrays.fill(bins, total / k);
        assertEquals(total % k == 0 && assign(d, d.size() - 1, bins), DivisorSetPartitions.layers(n, k));
      }
    }
  }
}
