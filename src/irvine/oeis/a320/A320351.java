package irvine.oeis.a320;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A320351 Number of connected multiset partitions of integer partitions of n.
 * @author Gregory Morse
 */
public class A320351 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A320351() {
    super(Mode.CONNECTED_PARTITION);
  }
}
