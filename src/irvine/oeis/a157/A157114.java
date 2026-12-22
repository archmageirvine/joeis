package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A157114 Triangle T(n, k) = binomial(n*k, n-k) + binomial(n*(n-k), k), read by rows.
 * @author Gregory Morse
 */
public class A157114 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A157114() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).multiply(k), Z.valueOf(n).subtract(k))
        .add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).multiply(n), Z.valueOf(k))));
  }
}
