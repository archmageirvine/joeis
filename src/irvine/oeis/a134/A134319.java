package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A134319 Triangle read by rows. T(n, k) = binomial(n, k)*(2^k - 1 + 0^k).
 * @author Gregory Morse
 */
public class A134319 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A134319() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.ONE.shiftLeft(k).subtract(1).add(Z.ZERO
        .pow(k))));
  }
}
