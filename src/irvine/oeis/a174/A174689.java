package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174689 Triangle T(n, k) = n! * binomial(n, k)^2 - n! + 1, read by rows.
 * @author Gregory Morse
 */
public class A174689 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174689() {
    super(0, 0, 0, (n, k) ->
      Functions.FACTORIAL.z(n).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).square())
        .subtract(Functions.FACTORIAL.z(n)).add(1));
  }
}
