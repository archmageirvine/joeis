package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A345907 Triangle giving the main antidiagonals of the matrices counting integer compositions by length and alternating sum (A345197).
 * @author Gregory Morse
 */
public class A345907 extends BaseTriangle {

  @Override
  public Z triangleElement(final int n, final int k) {
    return A345197.count(n + 1, n - k + 1, k + 1);
  }
}
