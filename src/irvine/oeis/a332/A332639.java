package irvine.oeis.a332;

import irvine.oeis.PartitionRunStatistics;

/**
 * A332639 Number of integer partitions of n whose negated run-lengths are not unimodal.
 * @author Gregory Morse
 */
public class A332639 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A332639() {
    super(0, false, p -> !unimodal(p, true));
  }
}
