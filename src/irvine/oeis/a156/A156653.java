package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A156653 Triangle T(n,k) = ((-1)^(n+k)/(n+1))*Sum_{j=0..n} (-1)^j*j!*Stirling2(n, j)* binomial(n-j, k)*binomial(n+j, j), read by rows.
 * @author Gregory Morse
 */
public class A156653 extends LambdaTable {

  /** Construct the sequence. */
  public A156653() {
    super(0, 0, n -> new Integer[] { 0, Math.max(0, n - 1) }, A156653::entry);
  }

  private static Z entry(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= n - k; ++j) {
      final Z term = Functions.FACTORIAL.z(j).multiply(Functions.STIRLING2.z(n, j))
        .multiply(Binomial.binomial(n - j, k)).multiply(Binomial.binomial(n + j, j));
      sum = sum.signedAdd(((n + k + j) & 1) == 0, term);
    }
    return sum.divide(n + 1);
  }
}
