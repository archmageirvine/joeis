package irvine.oeis.a319;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A319255 Number of strict antichains of multisets whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A319255 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A319255() {
    super(Mode.UNION_STRICT);
  }
}
