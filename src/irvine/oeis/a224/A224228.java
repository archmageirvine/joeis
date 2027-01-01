package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A224228 Matrix inverse of the triangle of Eulerian numbers T(n,k), 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A224228 extends Inverse {

  /** Construct the sequence. */
  public A224228() {
    super(0, new LambdaTriangle(0, 0, 0, (n, k) -> Functions.EULERIAN1.z(n + 1, k).multiply(((n - k + 1) & 2) == 0 ? 1 : -1)) { });
  }
}
