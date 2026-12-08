package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.ProgressionPartitionRows;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A328362 Triangle read by rows: T(n,k) is the sum of all parts k in all partitions of n into consecutive parts, (1 &lt;= k &lt;= n).
 * &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A328362 extends LambdaTriangle {

  /** Construct the sequence. */
  public A328362() {
    super(1, 1, 1,
      (n, k) -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, j) -> p <= k && k < p + j ? k : 0)));
  }
}
