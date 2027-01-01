package irvine.oeis.a233;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A233292 Triangle read by rows: T(n,k) is the number of partitions of n into at most four parts in which no part exceeds k, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A233292 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return n == 0 ? Z.ONE : IntegerPartition.count(n, p -> p.length <= 4 && p[0] <= k);
  }
}
