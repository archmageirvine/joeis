package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156763 Triangle T(n, k) = binomial(2*k, k)*binomial(n+k, n-k) + binomial(2*n-k, k)*binomial(2*(n-k), n-k), read by rows.
 * @author Gregory Morse
 */
public class A156763 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156763() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(n).subtract(k))
        .multiply(Functions.BINOMIAL.z(Z.TWO.multiply(k), Z.valueOf(k)))
        .add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).multiply(2), Z.valueOf(n).subtract(k))
        .multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(k), Z.valueOf(k)))));
  }
}
