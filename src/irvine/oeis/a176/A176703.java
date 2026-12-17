package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A176703 Coefficients of a recursive polynomial based on Chaitin's S expressions: a(0)=1; a(1)=x; a(2)=1; a(n)=vector(a(n-1)).reverse(a(n-1)).
 * @author Gregory Morse
 */
public class A176703 extends LambdaTable {

  // Expand the square root in the bivariate g.f. The m-th term after 1 is
  // C(m-1) x^(2m-1) (x+y(1-2x))^m / (1-2x)^(2m-1), with C the Catalan numbers.
  private static Z entry(final int n, final int k) {
    if (n <= 1) {
      return n == k ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int m = Math.max(1, k); 3 * m <= n + k + 1; ++m) {
      final int j = n + k + 1 - 3 * m;
      sum = sum.add(Functions.CATALAN.z(m - 1).multiply(Binomial.binomial(m, k)).multiply(Binomial.binomial(n - m - 1, j)).shiftLeft(j));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A176703() {
    super(0, 0, n -> new Integer[] {0, (n + 1) / 2}, A176703::entry);
  }
}
