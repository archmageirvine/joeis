package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193967
 * @author Gregory Morse
 */
public class A193967 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193967() {
    super((n, k) -> Functions.LUCAS.z(n - k + 1), (n, k) -> Functions.FIBONACCI.z(n - k + 1));
  }
}
