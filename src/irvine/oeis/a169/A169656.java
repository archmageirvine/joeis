package irvine.oeis.a169;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A169656 Triangle, read by rows, T(n, k) = (-1)^n*(n!/k!)^2*binomial(n-1, k-1).
 * @author Gregory Morse
 */
public class A169656 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A169656() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Z.NEG_ONE.pow(n)).multiply(new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(k)).square())
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
