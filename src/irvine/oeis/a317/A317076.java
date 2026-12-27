package irvine.oeis.a317;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A317076 Number of connected antichains of multisets with multiset-join a strongly normal multiset of size n.
 * @author Gregory Morse
 */
public class A317076 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A317076() {
    super(Mode.STRONG_JOIN);
  }
}
