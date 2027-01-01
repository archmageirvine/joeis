package irvine.oeis.a388;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A388712 Triangle read by rows where T(n,k) is the number of integer partitions of n into k parts without choosable initial intervals.
 * @author Gregory Morse
 */
public class A388712 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return n == 0 ? Z.ZERO : IntegerPartition.count(n, p -> {
      if (p.length != k) {
        return false;
      }
      for (int i = 0; i < p.length; ++i) {
        if (p[i] < p.length - i) {
          return true;
        }
      }
      return false;
    });
  }
}
