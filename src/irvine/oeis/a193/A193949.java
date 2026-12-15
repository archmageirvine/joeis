package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193949
 * @author Gregory Morse
 */
public class A193949 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193949() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Z.valueOf(n - k + 1).multiply(n + 1));
  }
}
