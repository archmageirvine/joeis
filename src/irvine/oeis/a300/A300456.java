package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A300456 a(n) = [x^n] Product_{k=1..n} ((1 + x^k)/(1 - x^k))^(n^k).
 * @author Gregory Morse
 */
public class A300456 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A300456() {
    super((n, j, r) -> (r & 1) == 0 ? Z.ZERO : Z.valueOf(n).pow(j).multiply2());
  }
}
