package irvine.oeis.a254;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A254933 Triangle used for the integral of even powers of the sine and cosine functions.
 * @author Gregory Morse
 */
public class A254933 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A254933() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Z.NEG_ONE.pow(k).multiply(Functions.FACTORIAL.z(n)), k)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n), Z.valueOf(n).subtract(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
