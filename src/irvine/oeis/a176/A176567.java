package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176567 Triangle T(n, k) = binomial(binomial(n, 2) + k, k) + binomial(binomial(n, 2) + n-k, n-k) - binomial(binomial(n, 2) + n, n), read by rows.
 * @author Gregory Morse
 */
public class A176567 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176567() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Functions.BINOMIAL.z(Z.valueOf(n), Z.TWO).add(k), Z.valueOf(k))
        .add(Functions.BINOMIAL.z(Functions.BINOMIAL.z(Z.valueOf(n), Z.TWO).add(n).subtract(k),
        Z.valueOf(n).subtract(k))).subtract(Functions.BINOMIAL.z(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.TWO).add(n), Z.valueOf(n))));
  }
}
