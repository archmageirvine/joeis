package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.a345.A345197;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A346632 Triangle read by rows giving the main diagonals of the matrices counting integer compositions by length and alternating sum (A345197).
 * @author Gregory Morse
 */
public class A346632 extends BaseTriangle {

  @Override
  public Z triangleElement(final int n, final int k) {
    return A345197.count(n + 1, k + 1, k + 1);
  }
}
