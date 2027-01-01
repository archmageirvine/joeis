package irvine.oeis.a388;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A388713 Triangle read by rows where T(n,k) is the number of superdiagonal multisets summing to n (reversed partitions of n) with maximum k.
 * @author Gregory Morse
 */
public class A388713 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return n == 0 ? Z.ZERO : IntegerPartition.count(n, p -> {
      if (p[0] != k) {
        return false;
      }
      for (int i = 0; i < p.length; ++i) {
        if (p[i] < p.length - i) {
          return false;
        }
      }
      return true;
    });
  }
}
