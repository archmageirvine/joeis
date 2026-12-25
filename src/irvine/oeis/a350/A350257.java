package irvine.oeis.a350;

import irvine.math.polynomial.ScaledTouchard;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A350257 Triangle read by rows. T(n, k) = k^n * BellPolynomial(n, k).
 * @author Gregory Morse
 */
public class A350257 extends LambdaTriangle {

  /** Construct the sequence. */
  public A350257() {
    super(0, (n, k) -> ScaledTouchard.value(n, k, 1).multiply(Z.valueOf(k).pow(n)));
  }
}
