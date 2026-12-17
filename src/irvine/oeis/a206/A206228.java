package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A206228 a(n) = [x^n] Product_{k=1..n} 1/(1 - x^k)^(n-k+1).
 * @author Gregory Morse
 */
public class A206228 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A206228() {
    super((n, j, r) -> Z.valueOf(n - j + 1));
  }
}
