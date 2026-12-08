package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A128046 Triangle read by rows: inverse of the lower triangular matrix (1/1; 1/1, 1/3; 1/1, 1/3, 1/5; ...).
 * @author Gregory Morse
 */
public class A128046 extends LambdaTriangle {

  /** Construct the sequence. */
  public A128046() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k == n ? 2L * n - 1 : k == n - 1 ? 1 - 2L * n : 0));
  }
}
