package irvine.oeis.a211;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;
import irvine.oeis.triangle.ComponentSizeTriangle;

/**
 * A211871 Number T(n,k) of permutations of n elements with no fixed points and largest cycle of length k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A211871 extends BaseTriangle {

  private final ComponentSizeTriangle mCounts = new ComponentSizeTriangle(k -> k < 2 ? Z.ZERO : Functions.FACTORIAL.z(k - 1), true) { };

  @Override
  public Z triangleElement(final int n, final int k) {
    return k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : mCounts.triangleElement(n, k).subtract(mCounts.triangleElement(n, k - 1));
  }
}
