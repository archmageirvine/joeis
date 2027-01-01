package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A135840 A135839 * A000012 as infinite lower triangular matrices.
 * @author Gregory Morse
 */
public class A135840 extends LambdaTriangle {

  /** Construct the sequence. */
  public A135840() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k == 1 ? (n + 2L) / 2 : (n - k + 2L) / 2));
  }
}
