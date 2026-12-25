package irvine.oeis.a362;

import irvine.oeis.triangle.IndexedSetPartitionBlocks;

/**
 * A362637 Number of partitions of [n] whose blocks are ordered with increasing least elements and where block i (except possibly the last) has size at least i.
 * @author Gregory Morse
 */
public class A362637 extends IndexedSetPartitionBlocks {

  /** Construct the sequence. */
  public A362637() {
    super(Bound.MINIMUM_EXCEPT_LAST);
  }
}
