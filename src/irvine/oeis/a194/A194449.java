package irvine.oeis.a194;

import irvine.oeis.triangle.ModularPartitionRegions;

/**
 * A194449 Largest part minus the number of parts &gt; 1 in the n-th region of the set of partitions of j, if 1 &lt;= n &lt;= A000041(j).
 * @author Gregory Morse
 */
public class A194449 extends ModularPartitionRegions {

  /** Construct the sequence. */
  public A194449() {
    super(Statistic.HEAD_RANK);
  }
}
