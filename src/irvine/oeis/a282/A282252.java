package irvine.oeis.a282;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A282252 Exponential Riordan array [Bessel_I(0,2*x)^2, x].
 * @author Gregory Morse
 */
public class A282252 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A282252() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n)
        .subtract(k), new Q(Z.valueOf(n).subtract(k), 2).floor()).square()).multiply(Z.NEG_ONE
        .pow(Z.valueOf(n).subtract(k)).add(1)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
