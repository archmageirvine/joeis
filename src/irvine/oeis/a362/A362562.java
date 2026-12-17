package irvine.oeis.a362;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A362562 Number of non-constant integer partitions of n having a unique mode equal to the mean.
 * @author Gregory Morse
 */
public class A362562 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A362562() {
    super(0, false, p -> p[0] != p[p.length - 1] && (long) mode(p) * p.length == sum(p));
  }
}
