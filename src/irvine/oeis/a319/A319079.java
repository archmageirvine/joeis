package irvine.oeis.a319;

import irvine.oeis.partition.MultisetAntichainCounts;

/**
 * A319079 Number of connected antichains of sets whose multiset union is an integer partition of n.
 * @author Gregory Morse
 */
public class A319079 extends MultisetAntichainCounts {

  /** Construct the sequence. */
  public A319079() {
    super(Mode.SET_UNION);
  }
}
