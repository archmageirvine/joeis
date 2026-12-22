package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156006 Triangle, read by rows, T(n, k) = ((n-k)/(n+k))*binomial(n+k, n) + (k/(2*n-k))*binomial(2*n -k, n), with T(0,0) = 1.
 * @author Gregory Morse
 */
public class A156006 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156006() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(n).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : new Q(Z.valueOf(n).subtract(k),
        Z.valueOf(n).add(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(n)))
        .add(new Q(k, Z.valueOf(2).multiply(n).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(2)
        .multiply(n).subtract(k), Z.valueOf(n))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
