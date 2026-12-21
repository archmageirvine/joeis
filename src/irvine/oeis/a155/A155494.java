package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A155494 Triangle T(n, k) = (k+1)*(n-k+1)*binomial(n,k) with T(n, 0) = T(n, n) = 1, read by rows.
 * @author Gregory Morse
 */
public class A155494 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A155494() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(n).subtract(k).multiply(k).equals(Z.ZERO) ? Z.ONE : Z.valueOf(k).add(1)
        .multiply(Z.valueOf(n).subtract(k).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k))));
  }
}
