package irvine.oeis.a114;

import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A114087 Triangle read by rows: T(n,k) is the number of partitions of n whose tails below their Durfee squares have size k (n&gt;=1; 0&lt;=k&lt;=n-1).
 * have size k (n&gt;=1; 0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A114087 extends LambdaTriangle {

  /** Construct the sequence. */
  public A114087() {
    super(1, 1, 0, new DurfeePartitionStatistics(Mode.ALL)::legArea);
  }
}
