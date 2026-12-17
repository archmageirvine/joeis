package irvine.oeis.a384;

import irvine.oeis.PartitionRunStatistics;

/**
 * A384884 Number of integer partitions of n with all distinct lengths of maximal gapless runs (decreasing by 0 or 1).
 * @author Gregory Morse
 */
public class A384884 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A384884() {
    super(0, true, p -> lengths(p, d -> d <= 1, false));
  }
}
