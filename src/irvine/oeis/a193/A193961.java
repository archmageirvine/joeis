package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193961
 * @author Gregory Morse
 */
public class A193961 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193961() {
    super((n, k) -> Z.valueOf(n - k + 1).square());
  }
}
