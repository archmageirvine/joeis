package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A110503 Triangle, read by rows, which shifts one column left under matrix inverse.
 * @author Gregory Morse
 */
public class A110503 extends LambdaTriangle {

  /** Construct the sequence. */
  public A110503() {
    super(0, (n, k) -> n.equals(k) || (k & 1) == 0 ? Z.ONE : Z.valueOf(n - k == 2 ? -2 : -1));
  }
}
