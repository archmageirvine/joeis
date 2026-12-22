package irvine.oeis.a247;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A247493 Triangle read by rows: T(n, k) = C(n, k)*C(2*k, k)/(k+1) - sum(j = 0..k, (-1)^j*(1-j)^n*C(k, j)/k!), 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A247493 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A247493() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(2)
        .multiply(k), Z.valueOf(k))), Z.valueOf(k).add(1)).subtract(Rationals.SINGLETON.sum(0, k,
        j -> new Q(Z.NEG_ONE.pow(j).multiply(Z.valueOf(1).subtract(j).pow(n))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j))), Functions.FACTORIAL.z(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
