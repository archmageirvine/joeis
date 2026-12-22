package irvine.oeis.a233;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A233440 Triangle read by rows: T(n, k) = n*binomial(n, k)*A000757(k), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A233440 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A233440() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(n)).multiply(new Q(Z.NEG_ONE
        .pow(k)).add(Rationals.SINGLETON.sum(0, Z.valueOf(k).subtract(1).longValueExact(),
        j -> new Q(Z.NEG_ONE.pow(j).multiply(Functions.FACTORIAL.z(k)), Z.valueOf(k).subtract(j))
        .divide(Functions.FACTORIAL.z(j)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
