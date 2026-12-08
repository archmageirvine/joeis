package irvine.oeis;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

import junit.framework.TestCase;

/**
 * Tests for products of partition multiplicities.
 * @author Gregory Morse
 */
public class PartitionMultiplicityProductsTest extends TestCase {

  private TreeMap<Z, Z> direct(final int n) {
    final TreeMap<Z, Z> counts = new TreeMap<>();
    final IntegerPartition partitions = new IntegerPartition(n);
    int[] p;
    while ((p = partitions.next()) != null) {
      final int[] freq = new int[n + 1];
      for (final int part : p) {
        ++freq[part];
      }
      Z product = Z.ONE;
      for (final int v : freq) {
        if (v > 0) {
          product = product.multiply(v);
        }
      }
      counts.merge(product, Z.ONE, Z::add);
    }
    return counts;
  }

  public void testEnumeration() {
    final PartitionMultiplicityProducts[] sequences = new PartitionMultiplicityProducts[26];
    for (int d = 1; d < sequences.length; ++d) {
      sequences[d] = new PartitionMultiplicityProducts(d);
      assertEquals(d == 1 ? Z.ONE : Z.ZERO, sequences[d].a(0));
    }
    final MaximumPartitionMultiplicityProduct worstCase = new MaximumPartitionMultiplicityProduct();
    assertEquals(Z.ONE, worstCase.maximum(0));
    assertEquals(Z.ONE, worstCase.count(0));
    final Map<Z, Integer> minimum = new TreeMap<>();
    minimum.put(Z.ONE, 0);
    for (int n = 1; n <= 30; ++n) {
      final TreeMap<Z, Z> expected = direct(n);
      assertEquals(expected, PartitionMultiplicityProducts.distribution(n));
      for (final Z product : expected.keySet()) {
        minimum.putIfAbsent(product, n);
      }
      for (int d = 1; d < sequences.length; ++d) {
        assertEquals(expected.getOrDefault(Z.valueOf(d), Z.ZERO), sequences[d].a(n));
      }
      assertEquals(expected.getOrDefault(Z.valueOf(n), Z.ZERO), PartitionMultiplicityProducts.count(n, n));
      assertEquals(expected.lastKey(), worstCase.maximum(n));
      assertEquals(expected.lastEntry().getValue(), worstCase.count(n));
    }
    for (final Map.Entry<Z, Integer> e : minimum.entrySet()) {
      assertEquals(Z.valueOf(e.getValue()), PartitionMultiplicityProducts.minimum(e.getKey()));
    }
  }

  public void testUpperEnvelopeAgainstQuadraticRecurrence() {
    final int limit = 260;
    Z[] values = new Z[limit + 1];
    Z[] counts = new Z[limit + 1];
    for (int n = 0; n <= limit; ++n) {
      values[n] = Z.valueOf(Math.max(n, 1));
      counts[n] = Z.ONE;
    }
    for (int part = 2; part <= limit; ++part) {
      final Z[] next = values.clone();
      final Z[] nextCounts = counts.clone();
      for (int n = part; n <= limit; ++n) {
        for (int r = 1; r * part <= n; ++r) {
          final int u = n - r * part;
          final Z candidate = values[u].multiply(r);
          final int cmp = candidate.compareTo(next[n]);
          if (cmp > 0) {
            next[n] = candidate;
            nextCounts[n] = counts[u];
          } else if (cmp == 0) {
            nextCounts[n] = nextCounts[n].add(counts[u]);
          }
        }
      }
      values = next;
      counts = nextCounts;
    }
    final MaximumPartitionMultiplicityProduct stats = new MaximumPartitionMultiplicityProduct();
    for (int n = 0; n <= limit; ++n) {
      assertEquals(values[n], stats.maximum(n));
      assertEquals(counts[n], stats.count(n));
    }
  }
}
