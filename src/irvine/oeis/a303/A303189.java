package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A303189 a(n) = [x^n] Product_{k=1..n} (1 - (n - k + 1)*x^k).
 * @author Gregory Morse
 */
public class A303189 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A303189() {
    super((n, j, r) -> Z.valueOf(n - j + 1).pow(r).negate());
  }
}
