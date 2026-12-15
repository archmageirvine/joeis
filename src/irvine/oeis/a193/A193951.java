package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193951
 * @author Gregory Morse
 */
public class A193951 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193951() {
    super((n, k) -> Z.valueOf(n - k + 1).multiply(n + 1), (n, k) -> Functions.FIBONACCI.z(n - k + 1));
  }
}
