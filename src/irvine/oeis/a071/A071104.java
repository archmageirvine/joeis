package irvine.oeis.a071;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A071104 Number of perfect matchings in variant of 2n-1 X 2n Aztec rectangle graph.
 * @author Gregory Morse
 */
public class A071104 extends A071103 {

  private int mOrder = 0;

  // Split at the hole into two m-row strips with factors f and g.
  // Across the cut (1+x)^m f agrees with (1-x)^m g below degree m
  // and its negative above degree m. Degree m is unconstrained.
  // Set g(x) = +/- f(-x) to separate the two parity classes.
  private Z[][] kernel(final int m, final int parity) {
    final int[] support = new int[m + 1];
    int k = 0;
    for (int j = 0; j <= 2 * m; ++j) {
      if (j == m || ((j & 1) == parity) == (j < m)) {
        support[k++] = j;
      }
    }
    // Coefficients of (1+x)^m f on this support are signed minors
    // of the first m Taylor coefficients at -1 (a scaled Vandermonde).
    Z product = Z.ONE;
    for (int i = 0; i <= m; ++i) {
      for (int j = 0; j < i; ++j) {
        product = product.multiply(support[i] - support[j]);
      }
    }
    for (int i = 1; i < m; ++i) {
      product = product.divide(Functions.FACTORIAL.z(i));
    }
    final Z[] f = new Z[2 * m + 1];
    Arrays.fill(f, Z.ZERO);
    for (int i = 0; i <= m; ++i) {
      Z c = product;
      for (int j = 0; j <= m; ++j) {
        if (j != i) {
          c = c.divide(Math.abs(support[i] - support[j]));
        }
      }
      f[support[i]] = ((support[i] + i) & 1) == 0 ? c : c.negate();
    }
    for (int i = 0; i < m; ++i) {
      for (int j = 1; j < f.length - i; ++j) {
        f[j] = f[j].subtract(f[j - 1]);
      }
    }
    final Z[][] rows = new Z[2 * m][];
    strip(rows, 0, m, Arrays.copyOf(f, m + 1));
    for (int j = 1 - parity; j <= m; j += 2) {
      f[j] = f[j].negate();
    }
    strip(rows, m, m, Arrays.copyOf(f, m + 1));
    return rows;
  }

  @Override
  public Z next() {
    final int m = ++mOrder + 1;
    // Two strip factors 2^(m(m-1)/2); the 2m center equations
    // gain a factor 2 each and the basis change costs 2^(m+1).
    return pairing(kernel(m, 0), kernel(m, 1), m).shiftLeft((long) m * m - 1);
  }
}
