package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156732 Triangle T(n, k) = ((n-2*k)^2/(n-k+1))*binomial(n+1, k+1), read by rows.
 * @author Gregory Morse
 */
public class A156732 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156732() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).subtract(Z.valueOf(2).multiply(k)).pow(2), Z.valueOf(n).subtract(k).add(1))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k).add(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
