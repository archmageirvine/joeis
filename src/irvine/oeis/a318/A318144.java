package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a008.A008284;
import irvine.oeis.triangle.Triangle;

/**
 * A318144 T(n, k) = (-1)^k*k!*P(n, k), where P(n, k) is the number of partitions of n of length k. Triangle read by rows, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A318144 extends Triangle {

  private final A008284 mPartitions = new A008284();

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    return mPartitions.a(n, k).multiply(Functions.FACTORIAL.z(k)).multiply((k & 1) == 0 ? 1 : -1);
  }
}
