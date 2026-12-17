package irvine.oeis.a332;

import irvine.oeis.PartitionRunStatistics;

/**
 * A332579 Number of integer partitions of n covering an initial interval of positive integers with non-unimodal run-lengths.
 * @author Gregory Morse
 */
public class A332579 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A332579() {
    super(0, false, p -> initial(p) && !unimodal(p, false));
  }
}
