package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A088897 T(n,k) = number of ordered pairs of integers (x,y) with x^2/n^2 + y^2/k^2 &lt;= 1, 1&lt;=k&lt;=n; triangular array, read by rows.
 * @author Gregory Morse
 */
public class A088897 extends BaseTriangle {

  /** Construct the sequence. */
  public A088897() {
    super(1, 1, 1);
  }

  /**
   * Count lattice points by vertical slices of the ellipse.
   * @param n horizontal radius
   * @param k vertical radius
   * @param strict exclude the boundary
   * @return number of points
   */
  public static Z count(final int n, final int k, final boolean strict) {
    final Z n2 = Z.valueOf(n).square();
    final long k2 = (long) k * k;
    Z total = Z.valueOf(2L * k + (strict ? -1 : 1));
    for (long x = 1; x <= (strict ? n - 1 : n); ++x) {
      final Z height = n2.subtract(x * x).multiply(k2).subtract(strict ? 1 : 0).divide(n2).sqrt();
      total = total.add(height.multiply(4)).add(2);
    }
    return total;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return count(n, k, false);
  }
}
