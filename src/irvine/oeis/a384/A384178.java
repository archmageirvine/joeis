package irvine.oeis.a384;

import irvine.oeis.PartitionRunStatistics;

/**
 * A384178 Number of strict integer partitions of n with all distinct lengths of maximal runs (decreasing by 1).
 * @author Gregory Morse
 */
public class A384178 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A384178() {
    super(0, true, p -> strict(p) && lengths(p, d -> d == 1, false));
  }
}
