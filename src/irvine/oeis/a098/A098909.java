package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A098909 Triangle T(n,k) of numbers of connected (unicyclic) graphs with unique cycle of length k (3&lt;=k&lt;=n), on n labeled nodes.
 * @author Gregory Morse
 */
public class A098909 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A098909() {
    super(3, 3, 3, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(k).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))))
        .multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(k).subtract(1).longValueExact()))
        .divide(2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
