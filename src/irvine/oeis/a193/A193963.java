package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193963
 * @author Gregory Morse
 */
public class A193963 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193963() {
    super((n, k) -> Z.valueOf(k + 1).square());
  }
}
