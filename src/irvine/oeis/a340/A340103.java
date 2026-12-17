package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A340103 a(n) = [x^n] Product_{k&gt;=1} (1 + n^(k-1)*x^k).
 * @author Gregory Morse
 */
public class A340103 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A340103() {
    super((n, j, r) -> (r & 1) == 0 ? Z.valueOf(n).pow((j - 1) * r).negate() : Z.valueOf(n).pow((j - 1) * r));
  }
}
