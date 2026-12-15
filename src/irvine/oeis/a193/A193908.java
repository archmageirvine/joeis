package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193908
 * @author Gregory Morse
 */
public class A193908 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193908() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 2), (n, k) -> Z.ONE.shiftLeft(k));
  }
}
