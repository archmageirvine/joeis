package irvine.oeis.a161;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A161645 First differences of A161644: number of new ON cells at generation n of the triangular cellular automaton described in A161644.
 * described in A161644.
 * @author Gregory Morse
 */
public class A161645 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A161645() {
    super(0, new MonotoneLatticeGrowth(Lattices.HONEYCOMB, 1, 1, Lattices.HONEYCOMB.origin()), false, null);
  }
}
