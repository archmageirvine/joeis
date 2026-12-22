package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A357613 Triangle read by rows T(n, k) = binomial(2*n, k) * binomial(3*n - k, 2*n).
 * @author Gregory Morse
 */
public class A357613 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A357613() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.THREE
        .multiply(n).subtract(k), Z.TWO.multiply(n))));
  }
}
