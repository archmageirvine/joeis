package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A094544 Triangle of a(n,m) = number of m-member minimal T_0-covers of an n-set (n &gt;= 0, 0&lt;= m &lt;=n).
 * @author Gregory Morse
 */
public class A094544 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A094544() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(k))
        .multiply(Functions.BINOMIAL.z(Z.ONE.shiftLeft(k).subtract(k).subtract(1), Z.valueOf(n)
        .subtract(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
