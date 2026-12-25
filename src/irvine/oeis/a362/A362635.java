package irvine.oeis.a362;

import irvine.oeis.triangle.IndexedSetPartitionBlocks;

/**
 * A362635 Number of partitions of [n] whose blocks are ordered with increasing least elements and where block i has size at least i.
 * @author Gregory Morse
 */
public class A362635 extends IndexedSetPartitionBlocks {

  /** Construct the sequence. */
  public A362635() {
    super(Bound.MINIMUM);
  }
}
