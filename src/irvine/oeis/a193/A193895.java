package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193895
 * @author Gregory Morse
 */
public class A193895 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193895() {
    super((n, k) -> Z.valueOf(n - k + 1), (n, k) -> Z.valueOf(k + 1));
  }
}
