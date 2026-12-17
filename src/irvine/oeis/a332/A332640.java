package irvine.oeis.a332;

import irvine.oeis.PartitionRunStatistics;

/**
 * A332640 Number of integer partitions of n such that neither the run-lengths nor the negated run-lengths are unimodal.
 * @author Gregory Morse
 */
public class A332640 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A332640() {
    super(0, false, p -> !unimodal(p, false) && !unimodal(p, true));
  }
}
