package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials.Statistic;

import junit.framework.TestCase;

/**
 * Enumerative tests of the q-binomial and q-factorial coefficients.
 * @author Gregory Morse
 */
public class QPolynomialFamiliesTest extends TestCase {

  public void testGaussianBinomials() {
    final GaussianBinomialPolynomials polynomials = new GaussianBinomialPolynomials();
    for (int n = 0; n <= 10; ++n) {
      final int[][] expected = new int[n + 1][n * n / 4 + 1];
      for (int word = 0; word < 1 << n; ++word) {
        int ones = 0;
        int inversions = 0;
        for (int i = 0; i < n; ++i) {
          if ((word & (1 << i)) != 0) {
            ++ones;
          } else {
            inversions += ones;
          }
        }
        ++expected[ones][inversions];
      }
      long maximumSquare = 0;
      for (int k = 0; k <= n; ++k) {
        long squareSum = 0;
        for (int j = 0; j < expected[k].length; ++j) {
          assertEquals(Z.valueOf(expected[k][j]), polynomials.slice(n, k, j));
          squareSum += (long) expected[k][j] * expected[k][j];
        }
        assertEquals(Z.valueOf(squareSum), polynomials.squareSum(n, k));
        maximumSquare = Math.max(maximumSquare, squareSum);
      }
      assertEquals(Z.valueOf(maximumSquare), polynomials.statistic(n, Statistic.MAXIMUM_SQUARE));
      for (int j = 0; j <= n * n / 4; ++j) {
        int total = 0;
        for (final int[] row : expected) {
          total += row[j];
        }
        assertEquals(Z.valueOf(total), polynomials.binaryWords(n, j));
      }
    }
  }

  private static void permutations(final int[] a, final int length, final int mask, final int[] counts) {
    if (length == a.length) {
      int inversions = 0;
      for (int i = 0; i < a.length; ++i) {
        for (int j = i + 1; j < a.length; ++j) {
          if (a[i] > a[j]) {
            ++inversions;
          }
        }
      }
      ++counts[inversions];
    } else {
      for (int v = 0; v < a.length; ++v) {
        final int bit = 1 << v;
        if ((mask & bit) == 0) {
          a[length] = v;
          permutations(a, length + 1, mask | bit, counts);
        }
      }
    }
  }

  public void testQFactorials() {
    final QFactorialPolynomials first = new QFactorialPolynomials(1);
    final QFactorialPolynomials second = new QFactorialPolynomials(2);
    for (int n = 0; n <= 8; ++n) {
      final int degree = n * (n - 1) / 2;
      final int[] expected = new int[degree + 1];
      permutations(new int[n], 0, 0, expected);
      long moment = 0;
      for (int j = 0; j <= degree; ++j) {
        assertEquals(Z.valueOf(expected[j]), first.coefficient(n, j));
        moment += (long) expected[j] * expected[j] * expected[j];
      }
      assertEquals(Z.valueOf(moment), first.moment(n, 3));
      for (int j = 0; j <= 2 * degree; ++j) {
        long convolution = 0;
        for (int h = Math.max(0, j - degree); h <= Math.min(j, degree); ++h) {
          convolution += (long) expected[h] * expected[j - h];
        }
        assertEquals(Z.valueOf(convolution), second.coefficient(n, j));
      }
      for (int q = -2; q <= 3; ++q) {
        Z value = Z.ZERO;
        for (int j = degree; j >= 0; --j) {
          value = value.multiply(q).add(expected[j]);
        }
        assertEquals(value, QFactorialPolynomials.evaluate(n, q));
      }
    }
  }

  public void testBasis() {
    for (int power = 1; power <= 2; ++power) {
      final QFactorialPolynomials basis = new QFactorialPolynomials(power);
      final QFactorialPolynomials product = new QFactorialPolynomials(power);
      for (int n = 0; n <= 22; ++n) {
        Z sum = Z.ZERO;
        for (int k = 0; k <= n; ++k) {
          sum = sum.add(basis.basis(k).multiply(product.coefficient(k + 1, n - k)));
        }
        assertEquals(n == 0 ? Z.ONE : n == 1 ? Z.NEG_ONE : Z.ZERO, sum);
      }
    }
  }
}
