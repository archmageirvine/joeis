package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193902
 * @author Gregory Morse
 */
public class A193902 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193902() {
    super((n, k) -> Z.ONE.shiftLeft(k));
  }
}
