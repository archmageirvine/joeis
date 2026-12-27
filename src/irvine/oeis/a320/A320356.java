package irvine.oeis.a320;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A320356 Number of strict connected antichains of multisets whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A320356 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A320356() {
    super(Mode.STRICT_UNION);
  }
}
