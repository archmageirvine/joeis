package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A177851 Triangle read by rows: T(n, m) = binomial(n + m - 3, m - 1)*(2 * m + n - 2) / m, for n&gt;=1 and 1&lt;=m&lt;=n.
 * @author Gregory Morse
 */
public class A177851 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A177851() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(2).multiply(k).add(n).subtract(2), k).multiply(Functions.BINOMIAL.z(Z.valueOf(n)
        .add(k).subtract(3), Z.valueOf(k).subtract(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
