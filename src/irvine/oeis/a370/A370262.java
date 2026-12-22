package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A370262 Triangle read by rows: T(n, k) = binomial(n+k, n-k)/(2*k + 1) * (2*n + 1)^k.
 * @author Gregory Morse
 */
public class A370262 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A370262() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(n).subtract(k)), Z.valueOf(2).multiply(k)
        .add(1)).multiply(Z.valueOf(2).multiply(n).add(1).pow(k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
