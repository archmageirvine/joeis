package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176860 Triangle, read by rows, T(n, k) = (-1)^k * (n-k+1)^(n+2) * binomial(n+1, k).
 * @author Gregory Morse
 */
public class A176860 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176860() {
    super(0, 0, 0, (n, k) ->
      Z.NEG_ONE.pow(k).multiply(Z.valueOf(n).subtract(k).add(1).pow(Z.valueOf(n).add(2)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k))));
  }
}
