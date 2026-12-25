package irvine.oeis.a350;

import irvine.math.polynomial.ScaledTouchard;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A350261 Triangle read by rows. T(n, k) = k^n * BellPolynomial(n, -1/k) for k &gt; 0, if k = 0 then T(n, k) = k^n.
 * @author Gregory Morse
 */
public class A350261 extends LambdaTriangle {

  /** Construct the sequence. */
  public A350261() {
    super(0, (n, k) -> k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : ScaledTouchard.value(n, -1, k));
  }
}
