package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A110319 Triangle read by rows: T(n,k) (1 &lt;= k &lt;= n) is number of RNA secondary structures of size n (i.e., with n nodes) having k blocks (an RNA secondary structure can be viewed as a restricted noncrossing partition).
 * @author Gregory Morse
 */
public class A110319 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A110319() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(1, k).multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(n).subtract(k)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(n).subtract(k).add(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
