package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A368982 Triangle read by rows: T(n, k) = binomial(n, k - 1) * (k - 1)^(k - 1) * (n - k) * (n - k + 1)^(n - k) / 2.
 * @author Gregory Morse
 */
public class A368982 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A368982() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(1))).multiply(new Q(Z.valueOf(k)
        .subtract(1)).pow(Z.valueOf(k).subtract(1).longValueExact())).multiply(Z.valueOf(n).subtract(k))
        .multiply(new Q(Z.valueOf(n).subtract(k).add(1)).pow(Z.valueOf(n).subtract(k).longValueExact()))
        .divide(2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
