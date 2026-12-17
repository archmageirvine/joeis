package irvine.oeis.a332;

import irvine.oeis.PartitionRunStatistics;

/**
 * A332638 Number of integer partitions of n whose negated run-lengths are unimodal.
 * @author Gregory Morse
 */
public class A332638 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A332638() {
    super(0, true, p -> unimodal(p, true));
  }
}
