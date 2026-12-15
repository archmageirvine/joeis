package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193953
 * @author Gregory Morse
 */
public class A193953 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193953() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Z.valueOf(n - k + 1));
  }
}
