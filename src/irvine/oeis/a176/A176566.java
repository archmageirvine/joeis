package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176566 Triangle T(n, k) = binomial(n*(n+1)/2 + k, k), read by rows.
 * @author Gregory Morse
 */
public class A176566 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176566() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Functions.BINOMIAL.z(Z.valueOf(n), Z.TWO).add(k), Z.valueOf(k)));
  }
}
