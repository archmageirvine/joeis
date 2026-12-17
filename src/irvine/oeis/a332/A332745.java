package irvine.oeis.a332;

import irvine.oeis.PartitionRunStatistics;

/**
 * A332745 Number of integer partitions of n whose run-lengths are either weakly increasing or weakly decreasing.
 * @author Gregory Morse
 */
public class A332745 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A332745() {
    super(0, true, p -> monotone(p, false));
  }
}
