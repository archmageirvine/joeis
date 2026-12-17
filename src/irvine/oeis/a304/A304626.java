package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A304626 a(n) = [x^n] Product_{k&gt;=1} ((1 + x^k)/(1 + x^(n*k)))^n.
 * @author Gregory Morse
 */
public class A304626 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A304626() {
    super((n, j, r) -> j % n == 0 ? Z.ZERO : Z.valueOf((r & 1) == 0 ? -n : n));
  }
}
