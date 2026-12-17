package irvine.oeis.a332;

import irvine.oeis.PartitionRunStatistics;

/**
 * A332577 Number of integer partitions of n covering an initial interval of positive integers with unimodal run-lengths.
 * @author Gregory Morse
 */
public class A332577 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A332577() {
    super(0, true, p -> initial(p) && unimodal(p, false));
  }
}
