package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A303483 a(n) = [x^n] Product_{k=1..n} ((1 + x^k)/(1 - x^k))^(n-k+1).
 * @author Gregory Morse
 */
public class A303483 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A303483() {
    super((n, j, r) -> (r & 1) == 0 ? Z.ZERO : Z.valueOf(n - j + 1).multiply2());
  }
}
