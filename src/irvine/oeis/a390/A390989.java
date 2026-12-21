package irvine.oeis.a390;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A390989 Triangle read by rows where T(n,k) is the number of integer partitions of n with first sums summing to k+n-1, where 0 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A390989 extends LambdaTriangle {

  /** Construct the sequence. */
  public A390989() {
    super(1, 1, 0, (n, k) -> IntegerPartition.count(n, p -> n + 1 - p[0] - p[p.length - 1] == k));
  }
}
