package irvine.oeis.a332;

import irvine.oeis.PartitionRunStatistics;

/**
 * A332746 Number of integer partitions of n such that either the run-lengths or the negated run-lengths are unimodal.
 * @author Gregory Morse
 */
public class A332746 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A332746() {
    super(0, true, p -> unimodal(p, false) || unimodal(p, true));
  }
}
