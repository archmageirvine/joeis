package irvine.oeis.a391;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A391956 a(n) = 1/Product_{i = 1..n} w_i, where w_i is the i-th weight factor for Laguerre-Gauss quadrature of degree n.
 * @author Gregory Morse
 */
public class A391956 extends LambdaSequence {

  /** Construct the sequence. */
  public A391956() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.product(1, n, k -> new Q(Z.valueOf(k)).pow(Z.valueOf(4).multiply(k)
        .subtract(Z.valueOf(2).multiply(n)).subtract(1).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
