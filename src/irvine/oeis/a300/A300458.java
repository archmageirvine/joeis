package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A300458 a(n) = [x^n] Product_{k=1..n} 1/(1 + x^k)^(n^k).
 * @author Gregory Morse
 */
public class A300458 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A300458() {
    super((n, j, r) -> (r & 1) == 0 ? Z.valueOf(n).pow(j) : Z.valueOf(n).pow(j).negate());
  }
}
