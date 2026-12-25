package irvine.oeis.a350;

import irvine.math.polynomial.ScaledTouchard;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A350263 Triangle read by rows. T(n, k) = BellPolynomial(n, -k).
 * @author Gregory Morse
 */
public class A350263 extends LambdaTriangle {

  /** Construct the sequence. */
  public A350263() {
    super(0, (n, k) -> ScaledTouchard.value(n, -k, 1));
  }
}
