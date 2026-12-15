package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193904
 * @author Gregory Morse
 */
public class A193904 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193904() {
    super((n, k) -> Z.ONE.shiftLeft(n - k), (n, k) -> Z.ONE.shiftLeft(k));
  }
}
