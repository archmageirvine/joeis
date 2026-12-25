package irvine.oeis.a300;

import irvine.oeis.recur.PartitionCoarsenings;

/**
 * A300384 In the ranked poset of integer partitions ordered by refinement, number of maximal chains from the local minimum to the partition with Heinz number n.
 * @author Gregory Morse
 */
public class A300384 extends PartitionCoarsenings {

  /** Construct the sequence. */
  public A300384() {
    super(Mode.DOWN);
  }
}
