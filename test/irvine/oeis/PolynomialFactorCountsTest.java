package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Factor-count comparisons with direct polynomial enumeration.
 * @author Gregory Morse
 */
public class PolynomialFactorCountsTest extends TestCase {

  private static List<Integer> bivariate(final int degree) {
    final List<Integer> monomials = new ArrayList<>();
    for (int j = 0; j <= degree; ++j) {
      for (int x = 0; x <= j; ++x) {
        monomials.add(1 << (x + 4 * (j - x)));
      }
    }
    final List<Integer> result = new ArrayList<>();
    for (int set = 1 << (monomials.size() - degree - 1); set < 1 << monomials.size(); ++set) {
      int polynomial = 0;
      for (int j = 0; j < monomials.size(); ++j) {
        if ((set & (1 << j)) != 0) {
          polynomial |= monomials.get(j);
        }
      }
      result.add(polynomial);
    }
    return result;
  }

  private static int times(final int a, final int b) {
    int sum = 0;
    for (int k = 0; a >>> k != 0; ++k) {
      if ((a & (1 << k)) != 0) {
        sum ^= b << k;
      }
    }
    return sum;
  }

  public void testBivariateBinary() {
    final MultivariateIrreduciblePolynomialSequence counts = new MultivariateIrreduciblePolynomialSequence(2, 2);
    assertEquals(Z.ONE, counts.next());
    assertEquals(Z.valueOf(bivariate(1).size()), counts.next());
    for (int n = 2; n <= 3; ++n) {
      final Set<Integer> reducible = new HashSet<>();
      for (final int a : bivariate(1)) {
        for (final int b : bivariate(n - 1)) {
          reducible.add(times(a, b));
        }
      }
      assertEquals(Z.valueOf(bivariate(n).size() - reducible.size()), counts.next());
    }
  }

  private static int remainder(int x, final int y) {
    for (int shift = Integer.numberOfLeadingZeros(y) - Integer.numberOfLeadingZeros(x); shift >= 0; --shift) {
      if (Integer.numberOfLeadingZeros(y) - Integer.numberOfLeadingZeros(x) == shift) {
        x ^= y << shift;
      }
    }
    return x;
  }

  private static int exactQuotient(final int x, final int y) {
    for (int q = 1; q <= x; ++q) {
      if (times(y, q) == x) {
        return q;
      }
    }
    throw new IllegalArgumentException();
  }

  public void testFactorStatistics() {
    final BinaryPolynomialFactorTriangle total = new BinaryPolynomialFactorTriangle(false);
    final BinaryPolynomialFactorTriangle distinct = new BinaryPolynomialFactorTriangle(true);
    for (int n = 1; n <= 6; ++n) {
      final int[] multiplicities = new int[n + 1];
      final int[] cardinalities = new int[n + 1];
      for (int f = 1 << n; f < 2 << n; ++f) {
        int remaining = f;
        int m = 0;
        int k = 0;
        // The least remaining divisor is irreducible; remove it completely.
        for (int divisor = 2; remaining != 1; ++divisor) {
          if (remainder(remaining, divisor) == 0) {
            ++k;
            do {
              ++m;
              remaining = exactQuotient(remaining, divisor);
            } while (remainder(remaining, divisor) == 0);
          }
        }
        ++multiplicities[m];
        ++cardinalities[k];
      }
      int max = n;
      while (cardinalities[max] == 0) {
        --max;
      }
      for (int k = 1; k <= n; ++k) {
        assertEquals(Z.valueOf(multiplicities[k]), total.next());
        if (k <= max) {
          assertEquals(Z.valueOf(cardinalities[k]), distinct.next());
        }
      }
    }
  }
}
