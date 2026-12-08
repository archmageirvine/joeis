package irvine.oeis.triangle;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.a003.A003266;
import irvine.oeis.a010.A010048;
import irvine.oeis.a144.A144712;
import irvine.oeis.a295.A295562;
import irvine.oeis.memory.MemorySequence;
import junit.framework.TestCase;

/**
 * Check product ratios, the sorted merge, and Fibonacci divisibility.
 * @author Gregory Morse
 */
public class ProductRatioTriangleTest extends TestCase {

  public void testPascalRecurrence() {
    final Sequence product = new ProductRatioTriangle(MemorySequence.cachedSequence(new A003266()));
    final Sequence recurrence = new A010048();
    for (int n = 0; n < 325; ++n) {
      assertEquals(recurrence.next(), product.next());
    }
  }

  public void testSortedMerge() {
    final Triangle product = new ProductRatioTriangle(MemorySequence.cachedSequence(new A003266()));
    final TreeSet<Z> expected = new TreeSet<>();
    final Z cutoff = Functions.FIBONACCI.z(31);
    for (int n = 0; n < 31; ++n) {
      for (int k = 0; k <= n; ++k) {
        final Z value = product.get(n, k);
        if (value.compareTo(cutoff) < 0) {
          expected.add(value);
        }
      }
    }
    final Sequence sorted = new A144712();
    for (final Z value : expected) {
      assertEquals(value, sorted.next());
    }
    assertEquals(cutoff, sorted.next());
  }

  public void testMiddleFibonomialValuation() {
    final int[] primes = {3, 5, 7};
    final int limit = 5000;
    final int[][] valuations = new int[primes.length][2 * limit + 1];
    final Sequence fib = new A000045().skip();
    for (int k = 1; k <= 2 * limit; ++k) {
      final Z value = fib.next();
      for (int j = 0; j < primes.length; ++j) {
        int v = valuations[j][k - 1];
        Z x = value;
        while (x.mod(primes[j]) == 0) {
          ++v;
          x = x.divide(primes[j]);
        }
        valuations[j][k] = v;
      }
    }
    final Sequence middle = new A295562();
    for (int k = 1; k <= limit; ++k) {
      boolean good = true;
      for (final int[] v : valuations) {
        good &= v[2 * k] == 2 * v[k];
      }
      if (good) {
        assertEquals(Z.valueOf(k), middle.next());
      }
    }
    assertTrue(middle.next().compareTo(Z.valueOf(limit)) > 0);
  }
}
