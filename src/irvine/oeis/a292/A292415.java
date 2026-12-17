package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A292415 a(n) = [x^n] Product_{k&gt;=1} (1 / (1 - 2^n*x^k)).
 * @author Gregory Morse
 */
public class A292415 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A292415() {
    super((n, j, r) -> Z.ONE.shiftLeft(n * r));
  }
}
