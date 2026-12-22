package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174690 Triangle T(n, k) = n!*binomial(n, k) - n! + 1, read by rows.
 * @author Gregory Morse
 */
public class A174690 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174690() {
    super(0, 0, 0, (n, k) ->
      Functions.FACTORIAL.z(n).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)))
        .subtract(Functions.FACTORIAL.z(n)).add(1));
  }
}
