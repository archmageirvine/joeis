package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.polynomial.ScaledTouchard;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A350258 Triangle read by rows. T(n, k) = k! * BellPolynomial(n, k).
 * @author Gregory Morse
 */
public class A350258 extends LambdaTriangle {

  /** Construct the sequence. */
  public A350258() {
    super(0, (n, k) -> ScaledTouchard.value(n, k, 1).multiply(Functions.FACTORIAL.z(k)));
  }
}
