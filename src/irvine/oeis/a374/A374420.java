package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A374420 Triangle T(n, k) for the number of permutations of symmetric group S_n with an odd number of non-fixed point cycles, without k &lt;= n particular fixed points.
 * @author Gregory Morse
 */
public class A374420 extends LambdaTriangle {

  /** Construct the sequence. */
  public A374420() {
    super(0, A374420::count);
  }

  private static Z count(final int n, final int k) {
    Z total = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z term = Binomial.binomial(k, j).multiply(Functions.FACTORIAL.z(n - j));
      total = (j & 1) == 0 ? total.add(term) : total.subtract(term);
    }
    return total.subtract(Z.valueOf(2L - n - k).shiftLeft(n - k).divide2()).divide2();
  }
}
