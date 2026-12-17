package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A300549 a(n) = [x^n] Product_{d|n} (1 + x^d)/(1 - x^d).
 * @author Gregory Morse
 */
public class A300549 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A300549() {
    super((n, j, r) -> n % j == 0 && (r & 1) != 0 ? Z.TWO : Z.ZERO);
  }
}
