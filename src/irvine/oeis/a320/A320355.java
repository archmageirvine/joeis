package irvine.oeis.a320;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A320355 Number of connected antichains of multisets whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A320355 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A320355() {
    super(Mode.CONNECTED_UNION);
  }
}
