package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A319754 a(n) = [x^n] Product_{k&gt;=1} (1 - x^k)/(1 - n*x^k).
 * @author Gregory Morse
 */
public class A319754 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A319754() {
    super((n, j, r) -> Z.valueOf(n).pow(r).subtract(1));
  }
}
