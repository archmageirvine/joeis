package irvine.oeis;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a095.A095777;
import irvine.oeis.a109.A109890;
import irvine.oeis.a112.A112046;
import irvine.oeis.a112.A112049;
import irvine.oeis.a145.A145142;
import junit.framework.TestCase;

/**
 * Independent checks of arithmetic root sequences and the scaled polynomial table.
 * @author Gregory Morse
 */
public class ArithmeticRootsTest extends TestCase {

  private static int legendre(final int a, final int p) {
    final int r = a % p;
    if (r == 0) {
      return 0;
    }
    for (int k = 1; k < p; ++k) {
      if (k * k % p == r) {
        return 1;
      }
    }
    return -1;
  }

  private static int jacobi(final int a, final int m) {
    int q = m;
    int sign = 1;
    for (int d = 3; d * d <= q; d += 2) {
      while (q % d == 0) {
        sign *= legendre(a, d);
        q /= d;
      }
    }
    return q == 1 ? sign : sign * legendre(a, q);
  }

  public void testJacobiRanks() {
    final A112046 primes = new A112046();
    final A112049 ranks = new A112049();
    for (int n = 1; n <= 300; ++n) {
      int p = 2;
      while (jacobi(p, 2 * n + 1) == 1) {
        ++p;
      }
      assertEquals(Z.valueOf(p), primes.next());
      assertEquals(Z.valueOf(p), Functions.PRIME.z(ranks.next()));
    }
  }

  public void testRadices() {
    final A095777 seq = new A095777();
    for (int n = 1; n <= 400; ++n) {
      int b = 2;
      if (n >= 10) {
        while (Integer.toString(n, b).chars().allMatch(Character::isDigit)) {
          ++b;
        }
      }
      assertEquals(Z.valueOf(b - 2), seq.next());
    }
  }

  public void testGreedyDivisors() {
    final A109890 seq = new A109890();
    final HashSet<Integer> used = new HashSet<>();
    int sum = 0;
    for (int n = 1; n <= 160; ++n) {
      int term = 1;
      while (used.contains(term) || sum % term != 0 && term % sum != 0) {
        ++term;
      }
      assertEquals(Z.valueOf(term), seq.next());
      used.add(term);
      sum += term;
      assertEquals(Z.valueOf(sum), seq.sum());
    }
  }

  public void testPolynomials() {
    final int limit = 11;
    final long[][] coefficients = new long[limit][limit];
    for (int n = 1; n < limit; ++n) {
      coefficients[1][n] = (n == 1 ? 1 : coefficients[1][n - 1]) + (n > 4 ? coefficients[1][n - 4] : 0);
      coefficients[0][n] = coefficients[1][n] - coefficients[1][n - 1];
    }
    for (int k = 2; k < limit; ++k) {
      for (int n = 1; n < limit; ++n) {
        coefficients[k][n] = coefficients[k][n - 1] + coefficients[k - 1][n];
      }
    }
    final A145142 triangle = new A145142();
    for (int n = 1; n < limit; ++n) {
      final Z[] row = new Z[n];
      for (int j = 0; j < n; ++j) {
        row[j] = triangle.next();
      }
      for (int k = 0; k < limit; ++k) {
        Z value = Z.ZERO;
        for (int j = n - 1; j >= 0; --j) {
          value = value.multiply(k).add(row[j]);
        }
        assertEquals(Functions.FACTORIAL.z(n - 1).multiply(coefficients[k][n]), value);
      }
    }
  }
}
