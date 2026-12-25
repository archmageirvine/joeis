package irvine.oeis.a400;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A400987 Triangle read by rows: T(n,k) = Sum_{j=0..k} C(k,j)*(-1)^(k-j)*Stirling2(n+j,j) for n &gt;= 0, 0 &lt;= k &lt;= 2*n.
 * @author Gregory Morse
 */
public class A400987 extends LambdaTable {

  /** Construct the sequence. */
  public A400987() {
    super(0, 0, n -> new Integer[] { 0, 2 * n }, A400987::entry);
  }

  private static Z entry(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z term = Binomial.binomial(k, j).multiply(Functions.STIRLING2.z(n + j, j));
      sum = sum.signedAdd(((k - j) & 1) == 0, term);
    }
    return sum;
  }
}
