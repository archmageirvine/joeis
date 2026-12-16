package irvine.oeis.a364;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A364055 Number of integer partitions of n satisfying (length) = (mean). Partitions of n into sqrt(n) parts.
 * @author Gregory Morse
 */
public class A364055 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A364055() {
    super(0, true, p -> (long) p.length * p.length == sum(p));
  }
}
