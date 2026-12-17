package irvine.oeis.a384;

import irvine.oeis.PartitionRunStatistics;

/**
 * A384888 Number of integer partitions of n with all equal lengths of maximal anti-runs (decreasing by more than 1).
 * @author Gregory Morse
 */
public class A384888 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A384888() {
    super(0, true, p -> lengths(p, d -> d > 1, true));
  }
}
