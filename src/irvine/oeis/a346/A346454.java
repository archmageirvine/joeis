package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A346454 a(n) = [x^n] Product_{k&gt;=1} (1 + n^(k+1)*x^k) / (1 - n^(k+1)*x^k).
 * @author Gregory Morse
 */
public class A346454 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A346454() {
    super((n, j, r) -> (r & 1) == 0 ? Z.ZERO : Z.valueOf(n).pow((j + 1) * r).multiply2());
  }
}
