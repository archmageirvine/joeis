package irvine.oeis.a320;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A320353 Number of antichains of multisets whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A320353 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A320353() {
    super(Mode.UNION);
  }
}
