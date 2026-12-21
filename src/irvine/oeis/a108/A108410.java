package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A108410 Triangle T(n,k) read by rows: number of 12312-avoiding matchings on [2n] with exactly k crossings (n &gt;= 1, 0 &lt;= k &lt;= n-1).
 * @author Gregory Morse
 */
public class A108410 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A108410() {
    super(1, 1, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(1), Z.valueOf(n).subtract(1))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(k), Z.valueOf(n).add(1))), n);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
