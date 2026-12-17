package irvine.oeis.a384;

import irvine.oeis.PartitionRunStatistics;

/**
 * A384887 Number of integer partitions of n with all equal lengths of maximal gapless runs (decreasing by 0 or 1).
 * @author Gregory Morse
 */
public class A384887 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A384887() {
    super(0, true, p -> lengths(p, d -> d <= 1, true));
  }
}
