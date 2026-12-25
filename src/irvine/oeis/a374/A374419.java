package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A374419 Triangle read by rows: T(n,k) = number of permutations in symmetric group S_n with an even number of non-fixed point cycles, without k&lt;=n particular fixed points.
 * @author Gregory Morse
 */
public class A374419 extends LambdaTriangle {

  /** Construct the sequence. */
  public A374419() {
    super(0, A374419::count);
  }

  private static Z count(final int n, final int k) {
    Z total = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z term = Binomial.binomial(k, j).multiply(Functions.FACTORIAL.z(n - j));
      total = (j & 1) == 0 ? total.add(term) : total.subtract(term);
    }
    return total.add(Z.valueOf(2L - n - k).shiftLeft(n - k).divide2()).divide2();
  }
}
