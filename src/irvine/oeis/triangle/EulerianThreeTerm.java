package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Three-term combinations of first-order Eulerian numbers.
 * @author Gregory Morse
 */
public class EulerianThreeTerm extends LambdaTriangle {

  /**
   * Construct the triangle.
   * @param multiplier linear coefficient parameter
   * @param add whether the third term is added rather than subtracted
   */
  protected EulerianThreeTerm(final int multiplier, final boolean add) {
    super(0, (n, k) -> element(n, k, multiplier, add));
  }

  private static Z eulerian(final int n, final int k) {
    if (n == 0 && k == 0) {
      return Z.ONE;
    }
    return k < 0 || k >= n ? Z.ZERO : Functions.EULERIAN1.z(n, k);
  }

  private static Z element(final int n, final int k, final int m, final boolean add) {
    if (n == 0) {
      return Z.ONE;
    }
    return eulerian(n, k - 1).multiply((long) m * (n - k) + 1)
      .add(eulerian(n, k).multiply((long) m * k + 1))
      .add(eulerian(n - 1, k - 1).multiply((add ? 1L : -1L) * m * k * (n - k)));
  }
}
