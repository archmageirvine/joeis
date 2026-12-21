package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A375855 Triangle read by rows: T(n, k) = 2^k * hypergeom([-n, -k], [], -1/2).
 * @author Gregory Morse
 */
public class A375855 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A375855() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.NEG_ONE.pow(k)).multiply(Rationals.SINGLETON.sum(0, k, j -> new Q(Z.valueOf(-2))
        .pow(Z.valueOf(k).subtract(j).longValueExact()).multiply(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j)))
        .multiply(Functions.FACTORIAL.z(j))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
