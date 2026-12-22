package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A143185 Triangle read by rows: T(n, k) = (1 + abs(n-2*k))*binomial(n,k), with T(n, 0) = T(n, n) = 1.
 * @author Gregory Morse
 */
public class A143185 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A143185() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(n).subtract(k).multiply(k).equals(Z.ZERO) ? Z.ONE : Z.valueOf(n).subtract(Z.TWO
        .multiply(k)).abs().add(1).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
