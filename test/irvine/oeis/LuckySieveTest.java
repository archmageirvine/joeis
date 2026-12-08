package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a083.A083221;
import irvine.oeis.a252.A252460;
import junit.framework.TestCase;

/**
 * Tests for lucky-sieve indexing and permutations.
 * @author Gregory Morse
 */
public class LuckySieveTest extends TestCase {

  public void testLiteralSieve() {
    final LuckySieve sieve = new LuckySieve();
    final int limit = 2000;
    final int[] rows = new int[limit + 1];
    final int[] columns = new int[limit + 1];
    List<Integer> alive = new ArrayList<>();
    for (int n = 1; n <= limit; ++n) {
      alive.add(n);
    }
    for (int stage = 1; stage <= alive.size(); ++stage) {
      final int pivot = stage == 1 ? 2 : alive.get(stage - 1);
      if (pivot > alive.size()) {
        break;
      }
      final List<Integer> rest = new ArrayList<>();
      for (int j = 0; j < alive.size(); ++j) {
        final int n = alive.get(j);
        if ((j + 1) % pivot == 0) {
          rows[n] = stage;
          columns[n] = (j + 1) / pivot;
          assertEquals(Z.valueOf(n), sieve.removal(stage, columns[n]));
        } else {
          rest.add(n);
        }
      }
      for (int j = 0; j < Math.min(20, rest.size()); ++j) {
        assertEquals(Z.valueOf(rest.get(j)), sieve.survivor(stage, j + 1));
      }
      alive = rest;
    }
    for (int j = 0; j < alive.size(); ++j) {
      rows[alive.get(j)] = j + 1;
      assertEquals(Z.valueOf(alive.get(j)), sieve.lucky(j + 1));
    }
    for (int n = 1; n <= limit; ++n) {
      final Z value = Z.valueOf(n);
      final Z[] located = sieve.locate(value);
      assertEquals(Z.valueOf(rows[n]), located[0]);
      assertEquals(Z.valueOf(columns[n]), located[1]);
      assertEquals(value, sieve.entry(rows[n], columns[n] + 1));
      if (n > 1) {
        final Z[] position = sieve.shiftedPosition(value);
        assertEquals(value, sieve.shiftedEntry(position[0].intValueExact(), position[1]));
      }
    }
  }

  public void testPermutations() {
    final LuckySieve sieve = new LuckySieve();
    for (long n = 2; n < 1000; ++n) {
      final Z index = Z.valueOf(n);
      final Z[] rc = sieve.shiftedPosition(sieve.permutation(index));
      assertEquals(index, LuckySieve.index(2, rc[0], rc[1]));
      for (final boolean mirrored : new boolean[] {false, true}) {
        final Z label = sieve.tree(n, mirrored);
        assertEquals(index, sieve.treeIndex(label, mirrored));
        assertEquals(label.multiply2(), sieve.tree(2 * n + (mirrored ? 0 : 1), mirrored));
        assertEquals(sieve.shift(label, 1), sieve.tree(2 * n + (mirrored ? 1 : 0), mirrored));
      }
    }
  }

  public void testEratosthenesInverse() {
    final Sequence permutation = new A083221();
    final Sequence inverse = new A252460();
    final List<Z> terms = new ArrayList<>();
    terms.add(Z.ONE);
    assertEquals(Z.ONE, inverse.next());
    for (int n = 2; n < 350; ++n) {
      final int index = inverse.next().intValueExact();
      while (terms.size() < index) {
        terms.add(permutation.next());
      }
      assertEquals(Z.valueOf(n), terms.get(index - 1));
    }
  }

  public void testEratosthenesRows() {
    final EratosthenesSieveArray array = new EratosthenesSieveArray();
    final int[] primes = {2, 3, 5, 7, 11, 13, 17, 19};
    for (int row = primes.length; row >= 1; --row) {
      final int p = primes[row - 1];
      final List<Z> expected = new ArrayList<>();
      for (int n = p; expected.size() < 60; n += p) {
        int f = 2;
        while (f < p && n % f != 0) {
          ++f;
        }
        if (f == p) {
          expected.add(Z.valueOf(n));
        }
      }
      assertEquals(expected.get(59), array.a(row, 60));
      for (int k = 1; k <= 60; ++k) {
        assertEquals(expected.get(k - 1), array.a(row, k));
      }
    }
  }
}
