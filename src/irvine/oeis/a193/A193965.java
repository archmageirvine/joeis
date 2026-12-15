package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193965
 * @author Gregory Morse
 */
public class A193965 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193965() {
    super((n, k) -> Functions.LUCAS.z(n - k + 1));
  }
}
