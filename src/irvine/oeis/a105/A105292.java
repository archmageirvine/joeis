package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A105292 Triangle read by rows: T(n,k) is the number of directed column-convex polyominoes of area n, having leftmost column of height k.
 * @author Gregory Morse
 */
public class A105292 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A105292() {
    super(1, 1, 1, (n, k) -> k.equals(n) ? Z.ONE : Functions.FIBONACCI.z(2L * (n - k) - 1).multiply(k));
  }
}
