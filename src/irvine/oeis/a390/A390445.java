package irvine.oeis.a390;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A390445 Heinz numbers of integer partitions that are not the first sums of any nonempty multiset.
 * @author Gregory Morse
 */
public class A390445 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A390445() {
    super(false, p -> A390444.preimages(p) == 0);
  }
}
