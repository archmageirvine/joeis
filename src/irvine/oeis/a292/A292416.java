package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A292416 a(n) = [x^n] Product_{k&gt;=1} (1 + 2^n*x^k) / (1 - 2^n*x^k).
 * @author Gregory Morse
 */
public class A292416 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A292416() {
    super((n, j, r) -> (r & 1) == 0 ? Z.ZERO : Z.ONE.shiftLeft(n * r).multiply2());
  }
}
