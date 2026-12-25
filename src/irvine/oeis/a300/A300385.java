package irvine.oeis.a300;

import irvine.oeis.recur.PartitionCoarsenings;

/**
 * A300385 In the ranked poset of integer partitions ordered by refinement, number of maximal chains from the partition with Heinz number n to the local maximum.
 * @author Gregory Morse
 */
public class A300385 extends PartitionCoarsenings {

  /** Construct the sequence. */
  public A300385() {
    super(Mode.UP);
  }
}
