package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A344094 a(n) = [x^n] Product_{k&gt;=1} (1 + n^(k+1)*x^k).
 * @author Gregory Morse
 */
public class A344094 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A344094() {
    super((n, j, r) -> (r & 1) == 0 ? Z.valueOf(n).pow((j + 1) * r).negate() : Z.valueOf(n).pow((j + 1) * r));
  }
}
