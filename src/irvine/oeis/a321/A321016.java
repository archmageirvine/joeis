package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.ProgressionPartitionRows;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A321016 Triangle read by rows: number of partitions of n into distinct and consecutive parts with largest part k (n &gt;= 1, 1 &lt;= k &lt;= n).
 * (n &gt;= 1, 1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A321016 extends LambdaTriangle {

  /** Construct the sequence. */
  public A321016() {
    super(1, 1, 1,
      (n, k) -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, j) -> p + j - 1 == k ? 1 : 0)));
  }
}
