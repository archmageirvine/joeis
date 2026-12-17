package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A304629 a(n) = [x^n] Product_{k&gt;=1} ((1 + x^k)/(1 + x^(5*k)))^n.
 * @author Gregory Morse
 */
public class A304629 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A304629() {
    super((n, j, r) -> j % 5 == 0 ? Z.ZERO : Z.valueOf((r & 1) == 0 ? -n : n));
  }
}
