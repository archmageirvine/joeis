package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A292419 a(n) = [x^n] Product_{k&gt;=1} (1 + n*x^k) / (1 - n*x^k).
 * @author Gregory Morse
 */
public class A292419 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A292419() {
    super((n, j, r) -> (r & 1) == 0 ? Z.ZERO : Z.valueOf(n).pow(r).multiply2());
  }
}
