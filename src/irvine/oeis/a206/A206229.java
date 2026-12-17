package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A206229 a(n) = [x^n] Product_{k=1..n} (1 + x^k)^(n-k+1).
 * @author Gregory Morse
 */
public class A206229 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A206229() {
    super((n, j, r) -> (r & 1) == 0 ? Z.valueOf(n - j + 1).negate() : Z.valueOf(n - j + 1));
  }
}
