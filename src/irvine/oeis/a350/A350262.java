package irvine.oeis.a350;

import irvine.math.polynomial.ScaledTouchard;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A350262 Triangle read by rows. T(n, k) = B(n, n - k + 1) where B(n, k) = k^n * BellPolynomial(n, -1/k) for k &gt; 0, if k = 0 then B(n, k) = k^n.
 * @author Gregory Morse
 */
public class A350262 extends LambdaTriangle {

  /** Construct the sequence. */
  public A350262() {
    super(0, (n, k) -> ScaledTouchard.value(n, -1, n - k + 1));
  }
}
