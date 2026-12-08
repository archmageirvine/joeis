package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.ProgressionPartitionRows;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A328361 Triangle read by rows: T(n,k) is the total number of k's in all partitions of n into consecutive parts, (1 &lt;= k &lt;= n).
 * (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A328361 extends LambdaTriangle {

  /** Construct the sequence. */
  public A328361() {
    super(1, 1, 1,
      (n, k) -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, j) -> p <= k && k < p + j ? 1 : 0)));
  }
}
