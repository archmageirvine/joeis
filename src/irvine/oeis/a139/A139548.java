package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A139548 Triangle T(n,k) with the coefficient of [x^k] of the polynomial (2*(x+1)^2)^n in row n, column k, 0&lt;=k&lt;=2n.
 * @author Gregory Morse
 */
public class A139548 extends LambdaTable {

  /** Construct the sequence. */
  public A139548() {
    super(0, 0, r -> new Integer[] {0, 2 * r}, (n, k) ->
      Z.ONE.shiftLeft(n).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(k))));
  }
}
