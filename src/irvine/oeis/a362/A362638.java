package irvine.oeis.a362;

import irvine.oeis.triangle.IndexedSetPartitionBlocks;

/**
 * A362638 Number of partitions of [n] whose blocks are ordered with increasing least elements and where block i has size at most i.
 * @author Gregory Morse
 */
public class A362638 extends IndexedSetPartitionBlocks {

  /** Construct the sequence. */
  public A362638() {
    super(Bound.MAXIMUM);
  }
}
