package irvine.oeis.a138;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A138785 Triangle read by rows: T(n,k) is the number of hook lengths equal to k among all hook lengths of all partitions of n (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A138785 extends LambdaTriangle {

  /** Construct the sequence. */
  public A138785() {
    super(1, 1, 1, (n, k) -> PartitionPartCounts.count(n, k).multiply(k));
  }
}
