package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193893
 * @author Gregory Morse
 */
public class A193893 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193893() {
    super((n, k) -> Z.valueOf(n - k + 1).multiply(n + 1));
  }
}
