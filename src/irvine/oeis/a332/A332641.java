package irvine.oeis.a332;

import irvine.oeis.PartitionRunStatistics;

/**
 * A332641 Number of integer partitions of n whose run-lengths are neither weakly increasing nor weakly decreasing.
 * @author Gregory Morse
 */
public class A332641 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A332641() {
    super(0, false, p -> !monotone(p, false));
  }
}
