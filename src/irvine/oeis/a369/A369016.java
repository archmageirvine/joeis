package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A369016 Triangle read by rows: T(n, k) = binomial(n - 1, k - 1) * (k - 1)^(k - 1) * (n - k) * (n - k + 1)^(n - k - 1).
 * @author Gregory Morse
 */
public class A369016 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A369016() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1)))
        .multiply(new Q(Z.valueOf(k).subtract(1)).pow(Z.valueOf(k).subtract(1).longValueExact()))
        .multiply(Z.valueOf(n).subtract(k)).multiply(new Q(Z.valueOf(n).subtract(k).add(1))
        .pow(Z.valueOf(n).subtract(k).subtract(1).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
