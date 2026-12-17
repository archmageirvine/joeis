package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A303174 a(n) = [x^n] Product_{k=1..n} 1/(1 + x^k)^(n-k+1).
 * @author Gregory Morse
 */
public class A303174 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A303174() {
    super((n, j, r) -> (r & 1) == 0 ? Z.valueOf(n - j + 1) : Z.valueOf(n - j + 1).negate());
  }
}
