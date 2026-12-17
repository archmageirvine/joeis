package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A292418 a(n) = [x^n] Product_{k&gt;=1} (1 + n^2*x^k) / (1 - n^2*x^k).
 * @author Gregory Morse
 */
public class A292418 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A292418() {
    super((n, j, r) -> (r & 1) == 0 ? Z.ZERO : Z.valueOf(n).pow(2 * r).multiply2());
  }
}
