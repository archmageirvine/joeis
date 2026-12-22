package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A139524 Triangle T(n,k) read by rows: the coefficient of [x^k] of the polynomial 2*(x+1)^n + 2^n in row n, column k.
 * @author Gregory Morse
 */
public class A139524 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A139524() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(k).equals(Z.ZERO) ? Z.ONE.shiftLeft(n).add(2) : Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k)).multiply(2));
  }
}
