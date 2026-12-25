package irvine.oeis.a317;

import irvine.oeis.recur.PartitionCoarsenings;

/**
 * A317141 In the ranked poset of integer partitions ordered by refinement, number of integer partitions coarser (greater) than or equal to the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A317141 extends PartitionCoarsenings {

  /** Construct the sequence. */
  public A317141() {
    super(Mode.COARSENINGS);
  }
}
