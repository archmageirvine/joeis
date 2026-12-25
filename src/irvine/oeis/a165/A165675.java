package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A165675 Triangle read by rows. T(n, k) = (n - k + 1)! * H(k, n - k), where H are the hyperharmonic numbers. For 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A165675 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Functions.FACTORIAL.z(n);
    }
    if (k == n) {
      return Z.valueOf(1);
    }
    return Z.valueOf(n).subtract(k).add(1).multiply(get(n - 1, k)).add(get(n - 1, k - 1));
  }
}
