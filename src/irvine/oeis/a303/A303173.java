package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A303173 a(n) = [x^n] Product_{k=1..n} (1 - x^k)^(n-k+1).
 * @author Gregory Morse
 */
public class A303173 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A303173() {
    super((n, j, r) -> Z.valueOf(n - j + 1).negate());
  }
}
