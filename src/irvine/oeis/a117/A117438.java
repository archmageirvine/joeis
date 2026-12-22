package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A117438 Triangle T(n, k) = binomial(2*n-k, k)*(-4)^(n-k), read by rows.
 * @author Gregory Morse
 */
public class A117438 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A117438() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(k), Z.valueOf(k)))
        .multiply(new Q(Z.valueOf(-4)).pow(Z.valueOf(n).subtract(k).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
