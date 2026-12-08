package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a003.A003309;
import irvine.oeis.a125.A125005;
import junit.framework.TestCase;

/**
 * Tests for ludic indexing and magic-square order counts.
 * @author Gregory Morse
 */
public class LudicMagicTest extends TestCase {

  public void testLudicSieve() {
    final LudicSieve sieve = new LudicSieve();
    List<Integer> survivors = new ArrayList<>();
    for (int n = 2; n < 1000; ++n) {
      survivors.add(n);
    }
    for (int row = 1; !survivors.isEmpty(); ++row) {
      final int pivot = survivors.get(0);
      final List<Integer> rest = new ArrayList<>();
      for (int k = 0; k < survivors.size(); ++k) {
        final int n = survivors.get(k);
        assertEquals(Z.valueOf(n), sieve.survivor(row, k + 1));
        if (k % pivot == 0) {
          final int column = k / pivot + 1;
          assertEquals(Z.valueOf(n), sieve.a(row, column));
          final Z[] position = sieve.position(Z.valueOf(n));
          assertEquals(Z.valueOf(row), position[0]);
          assertEquals(Z.valueOf(column), position[1]);
          assertEquals(Z.valueOf(pivot), sieve.first(Z.valueOf(n)));
        } else {
          rest.add(n);
        }
      }
      survivors = rest;
    }
  }

  public void testMagicOrders() {
    final int[] expected = new int[15001];
    for (int k = 3; k * (k * k + 1) / 2 < expected.length; ++k) {
      for (int total = k * (k * k + 1) / 2; total < expected.length; total += k) {
        ++expected[total];
      }
    }
    final Sequence counts = new A125005();
    for (int n = 1; n < expected.length; ++n) {
      assertEquals("Magic sum " + n, Z.valueOf(expected[n]), counts.next());
    }
  }

  public void testLargeLudicCoordinates() {
    final LudicSieve sieve = new LudicSieve();
    for (final Z col : new Z[] {Z.ONE.shiftLeft(61), Z.ONE.shiftLeft(70).add(3), Z.ONE.shiftLeft(200)}) {
      for (int row = 1; row <= 50; ++row) {
        final Z term = sieve.a(row, col);
        final Z[] located = sieve.position(term);
        assertEquals(Z.valueOf(row), located[0]);
        assertEquals(col, located[1]);
        assertEquals(term, sieve.shift(sieve.shift(term, 1), -1));
      }
    }
  }

  public void testExistingLudicGenerator() {
    final LudicSieve sieve = new LudicSieve();
    final A003309 seq = new A003309();
    assertEquals(Z.ONE, seq.next());
    for (int row = 1; row <= 100; ++row) {
      assertEquals(seq.next(), sieve.pivot(row));
    }
  }

  public void testLudicFactorCounts() {
    final LudicSieve sieve = new LudicSieve();
    for (long n = 1; n <= 2000; ++n) {
      for (final boolean distinct : new boolean[] {false, true}) {
        Z value = Z.valueOf(n);
        int factors = 0;
        while (!value.isOne()) {
          final Z rest = sieve.discard(value, distinct);
          assertTrue(rest.compareTo(value) < 0);
          value = rest;
          ++factors;
        }
        assertEquals(Z.valueOf(factors), sieve.factorCount(Z.valueOf(n), distinct));
      }
    }
  }
}
