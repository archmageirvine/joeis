package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156862 Triangle read by rows: T(n, k) = 2^k - binomial(n, k+1) + 2^(n-k) - binomial(n, n-k+1).
 * @author Gregory Morse
 */
public class A156862 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156862() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.ONE.shiftLeft(k).subtract(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).add(1))))
        .add(new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k).longValueExact())
        .subtract(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(n).subtract(k).add(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
