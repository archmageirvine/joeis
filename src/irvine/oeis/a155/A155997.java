package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A155997 Triangle read by rows: T(n, k) = f(n, k) + f(n, n-k), where f(n, k) = binomial(n, k)*(1 + (-1)^k)/2.
 * @author Gregory Morse
 */
public class A155997 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A155997() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).add(Z.NEG_ONE.pow(k)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)))), 2)
        .add(new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(n).subtract(k)).add(Z.NEG_ONE
        .pow(Z.valueOf(n).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(n)
        .subtract(k)))), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
