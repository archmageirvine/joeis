package irvine.oeis.a365;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A365659 Number of strict integer partitions of n that either have (1) length 2, or (2) greatest part n/2.
 * @author Gregory Morse
 */
public class A365659 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A365659() {
    super(0, false, p -> strict(p) && (p.length == 2 || 2L * p[0] == sum(p)));
  }
}
