package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A107105 Triangle, read by rows, where T(n,k) = C(n,k)*(C(n,k) + 1)/2, n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A107105 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A107105() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k)).add(1)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
