package irvine.oeis.a320;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A320449 Number of antichains of sets whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A320449 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A320449() {
    super(Mode.UNION_SET);
  }
}
