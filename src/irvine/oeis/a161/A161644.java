package irvine.oeis.a161;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A161644 Number of ON states after n generations of cellular automaton based on triangles.
 * @author Gregory Morse
 */
public class A161644 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A161644() {
    super(0, new MonotoneLatticeGrowth(Lattices.HONEYCOMB, 1, 1, Lattices.HONEYCOMB.origin()), true, null);
  }
}
