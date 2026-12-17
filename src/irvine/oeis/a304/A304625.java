package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A304625 a(n) = [x^n] Product_{k&gt;=1} ((1 - x^(n*k))/(1 - x^k))^n.
 * @author Gregory Morse
 */
public class A304625 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A304625() {
    super((n, j, r) -> j % n == 0 ? Z.ZERO : Z.valueOf(n));
  }
}
