package irvine.oeis.a384;

import irvine.oeis.PartitionRunStatistics;

/**
 * A384882 Number of integer partitions of n with all distinct lengths of maximal runs of consecutive parts decreasing by 1 but not by 0.
 * @author Gregory Morse
 */
public class A384882 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A384882() {
    super(0, true, p -> lengths(p, d -> d == 1, false));
  }
}
