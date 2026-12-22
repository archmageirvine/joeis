package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A161628 E.g.f.: A(x,y) = LambertW(x*y*exp(x))/(x*y*exp(x)), as a triangle of coefficients T(n,k) = [x^n*y^k/n! ] A(x,y), read by rows.
 * @author Gregory Morse
 */
public class A161628 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A161628() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.NEG_ONE.pow(k).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))))
        .multiply(new Q(Z.valueOf(k).add(1)).pow(Z.valueOf(k).subtract(1).longValueExact()))
        .multiply(new Q(Z.valueOf(k)).pow(Z.valueOf(n).subtract(k).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
