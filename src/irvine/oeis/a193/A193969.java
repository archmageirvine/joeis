package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193969
 * @author Gregory Morse
 */
public class A193969 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193969() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Functions.LUCAS.z(n - k + 1));
  }
}
