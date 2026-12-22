package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A173077 Triangle T(n, k, q) = binomial(n, k) - 1 + q^floor(n/2)*binomial(n-2, k-1) with T(n, 0, q) = T(n, n, q) = 1 and q = 3, read by rows.
 * @author Gregory Morse
 */
public class A173077 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A173077() {
    super(0, 0, 0, (n, k) -> {
      final Q value = (Z.valueOf(k).equals(Z.valueOf(0)) || Z.valueOf(k).equals(Z.valueOf(n))) ? new Q(Z.valueOf(1)) : new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).subtract(1)).add(new Q(Z.valueOf(3)).pow(new Q(n, 2).floor().longValueExact()).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(2), Z.valueOf(k).subtract(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
