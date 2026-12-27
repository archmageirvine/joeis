package irvine.oeis.a320;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A320450 Number of strict antichains of sets whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A320450 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A320450() {
    super(Mode.UNION_STRICT_SET);
  }
}
