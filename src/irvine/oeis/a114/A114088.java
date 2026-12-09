package irvine.oeis.a114;

import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A114088 Triangle read by rows: T(n,k) is number of partitions of n whose tail below its Durfee square has k parts (n &gt;= 1; 0 &lt;= k &lt;= n-1).
 * (n &gt;= 1; 0 &lt;= k &lt;= n-1).
 * @author Gregory Morse
 */
public class A114088 extends LambdaTriangle {

  /** Construct the sequence. */
  public A114088() {
    super(1, 1, 0, new DurfeePartitionStatistics(Mode.ALL)::legLength);
  }
}
