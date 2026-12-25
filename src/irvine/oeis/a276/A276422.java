package irvine.oeis.a276;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A276422 Triangle read by rows: T(n,k) is the number of partitions of n for which the sum of its odd singletons is k (0&lt;=k&lt;=n). A singleton in a partition is a part that occurs exactly once.
 * @author Gregory Morse
 */
public class A276422 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A276422() {
    super(0, 0, 0, 1, 1, 0, n -> n, false, (p, m) -> (p & 1) == 1 && m == 1 ? p : 0);
  }
}
