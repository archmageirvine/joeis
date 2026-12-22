package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A143188 Triangle read by rows: T(n, k) = f(k) for 1 &lt;= k &lt;= floor(n/2), T(n, k) = f(n-k) for floor(n/2) &lt; k &lt;= n-1, with T(n, 0) = 1, T(n, n) = 1, and f(k) = (1/2)*(3-(-1)^k)*k*binomial(n, k).
 * @author Gregory Morse
 */
public class A143188 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A143188() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(n).subtract(k).multiply(k).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : ((Z.valueOf(k)
        .compareTo(new Q(n, 2).floor()) <= 0) ? new Q(Z.valueOf(3).subtract(Z.NEG_ONE.pow(k)).multiply(k)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))), 2) : new Q(Z.valueOf(3)
        .subtract(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k))).multiply(Z.valueOf(n).subtract(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(n).subtract(k))), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
