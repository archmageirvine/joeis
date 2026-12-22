package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A134060 Triangle T(n,k) = A124927(n,k) + A134058(n,k) - A007318(n,k), read by rows.
 * @author Gregory Morse
 */
public class A134060 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A134060() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(3)
        .subtract(Z.valueOf(k).equals(Z.ZERO) ? Z.ONE : Z.ZERO)
        .subtract(Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Z.ZERO));
  }
}
