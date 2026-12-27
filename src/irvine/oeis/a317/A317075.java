package irvine.oeis.a317;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A317075 Number of connected antichains of multisets with multiset-join a normal multiset of size n.
 * @author Gregory Morse
 */
public class A317075 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A317075() {
    super(Mode.NORMAL_JOIN);
  }
}
