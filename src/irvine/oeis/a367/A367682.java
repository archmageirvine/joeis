package irvine.oeis.a367;

import java.util.Arrays;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A367682 Number of integer partitions of n whose multiset of multiplicities is the same as their multiset multiplicity kernel.
 * @author Gregory Morse
 */
public class A367682 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A367682() {
    super(0, true, p -> Arrays.equals(Arrays.stream(runs(p)).sorted().toArray(), A367579.kernel(p, false)));
  }
}
