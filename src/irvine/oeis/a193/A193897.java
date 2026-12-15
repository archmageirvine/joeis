package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193897
 * @author Gregory Morse
 */
public class A193897 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193897() {
    super((n, k) -> Z.valueOf(k + 1));
  }
}
