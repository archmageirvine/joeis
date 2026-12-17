package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A303188 a(n) = [x^n] Product_{k=1..n} (1 + (n - k + 1)*x^k).
 * @author Gregory Morse
 */
public class A303188 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A303188() {
    super((n, j, r) -> (r & 1) == 0 ? Z.valueOf(n - j + 1).pow(r).negate() : Z.valueOf(n - j + 1).pow(r));
  }
}
