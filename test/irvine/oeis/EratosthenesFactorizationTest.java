package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.a122.A122111;
import irvine.oeis.a241.A241909;
import junit.framework.TestCase;

/**
 * Tests for the Eratosthenes factorization and associated permutations.
 * @author Gregory Morse
 */
public class EratosthenesFactorizationTest extends TestCase {

  public void testLiteralCoordinatesAndRecursiveCode() {
    final EratosthenesFactorization model = new EratosthenesFactorization();
    final PrimeShiftFactors shifter = new PrimeShiftFactors(false);
    final List<Integer> primes = new ArrayList<>();
    final Map<Integer, Integer> counts = new HashMap<>();
    final List<Z> code = new ArrayList<>();
    code.add(Z.ZERO);
    code.add(Z.ONE);
    for (int n = 2; n <= 2000; ++n) {
      int p = 2;
      while (n % p != 0) {
        ++p;
      }
      if (p == n) {
        primes.add(p);
      }
      final int row = primes.indexOf(p) + 1;
      final int column = counts.merge(p, 1, Integer::sum);
      final Z value = Z.valueOf(n);
      assertEquals(row, model.row(value));
      assertEquals(Z.valueOf(column), model.column(value, false));
      assertEquals(value, model.entry(row, Z.valueOf(column), false));
      final Z expected = shifter.shift(Jaguar.factor(code.get(column).multiply2()), row - 1).product();
      code.add(expected);
      assertEquals(expected, model.factors(value).product());
      assertEquals(value, model.inverse(expected));
      assertEquals(expected.divide(p), model.factors(model.discard(value, false)).product());
      Z rest = expected;
      while (rest.mod(p) == 0) {
        rest = rest.divide(p);
      }
      assertEquals(rest, model.factors(model.discard(value, true)).product());
      assertEquals(value, model.exchange(model.exchange(value, true), false));
    }
  }

  public void testPrimeIndexInvolution() {
    final A241909 perm = new A241909();
    final A122111 conjugation = new A122111();
    for (int n = 1; n <= 300; ++n) {
      assertEquals(Z.valueOf(n), perm.a(perm.a(n)));
      assertEquals(Z.valueOf(n), conjugation.a(conjugation.a(n)));
    }
    assertEquals(Z.ONE.shiftLeft(168), perm.a(997));
    assertEquals(Z.valueOf(997), perm.a(Z.ONE.shiftLeft(168)));
  }

  public void testSparseRanks() {
    final EratosthenesFactorization model = new EratosthenesFactorization();
    for (final int p : new int[] {3, 5, 7, 11, 13, 17, 19, 23}) {
      final int limit = p * p * p * p;
      long expected = 0;
      for (int c = 1; c <= limit; ++c) {
        int d = 2;
        while (d < p && c % d != 0) {
          ++d;
        }
        if (d == p) {
          ++expected;
        }
      }
      assertEquals(Z.valueOf(expected), model.column(Z.valueOf((long) p * limit), false));
    }
    final long bound = 823543;
    long count = 0;
    for (long n = 1; n <= bound; ++n) {
      if ((n & 1) != 0 && n % 3 != 0 && n % 5 != 0) {
        ++count;
      }
    }
    assertEquals(Z.valueOf(7 * bound), model.entry(4, Z.valueOf(count), false));
  }
}
