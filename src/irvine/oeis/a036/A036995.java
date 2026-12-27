package irvine.oeis.a036;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A036995 Triangle of numbers a(i,j), i+j = n &gt;= 2, giving number of words in a certain language with i 0's, j 1's, ending with 1.
 * @author Gregory Morse
 */
public class A036995 extends Triangle {

  // Coefficient of x^(n-j)y^j in Mathar's generating function.
  private Z f(final int n, final int j) {
    return j <= 0 || j >= n ? Z.ZERO : get(n - 2, j - 1);
  }

  private Z pair(final int n, final int j) {
    return f(n, j).add(f(n, n - j));
  }

  @Override
  protected Z compute(final int n, final int k) {
    final int i = n + 1 - k;
    final int j = k + 1;
    Z sum = f(i, j % i);
    if (j > 1) {
      sum = sum.add(pair(j - 1, i % (j - 1)));
    }
    if (i > 1) {
      for (int m = 1; m * (i - 1) < j; ++m) {
        final int r = j - m * (i - 1);
        for (int s = Math.max(1, r - i + 2); s <= Math.min(m, r - 1); ++s) {
          sum = sum.add(pair(i - 1, r - s));
        }
      }
    }
    // Contributions from the nonrecursive summand g(x,y).
    if (j == i + 1) {
      sum = sum.add(1);
    }
    if (j > 1 && i > j - 1 && i % (j - 1) == 0) {
      sum = sum.add(1);
    }
    for (int m = 1; m * i <= j; ++m) {
      if (j == m * i || (i > 1 && j == m * i + i - 1)) {
        sum = sum.add(1);
      }
    }
    if (i > 1) {
      for (int m = 1; (m + 2) * (i - 1) < j; ++m) {
        if (j <= (m + 2) * (i - 1) + m) {
          sum = sum.add(1);
        }
      }
    }
    return sum;
  }
}
