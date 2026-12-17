package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A304628 a(n) = [x^n] Product_{k&gt;=1} ((1 + x^k)/(1 + x^(4*k)))^n.
 * @author Gregory Morse
 */
public class A304628 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A304628() {
    super((n, j, r) -> j % 4 == 0 ? Z.ZERO : Z.valueOf((r & 1) == 0 ? -n : n));
  }
}
