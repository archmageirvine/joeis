package irvine.oeis.a257;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A257050 Array a(m,n) (m&gt;0, n&gt;=0) of quotient of de Bruijn alternating sums of m-th powers of binomial coefficients, listed by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A257050 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A257050() {
    super(1, 1, 0, 1, (m, n) -> {
      Z sum = Z.ZERO;
      for (int k = -n; k <= n; ++k) {
        sum = sum.signedAdd((k & 1) == 0, Binomial.binomial(2L * n, n + k).pow(m));
      }
      return sum.divide(Binomial.binomial(2L * n, n));
    });
  }
}
