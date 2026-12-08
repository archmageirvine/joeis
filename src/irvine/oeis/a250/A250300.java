package irvine.oeis.a250;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A250300 Number of ON states after n generations of cellular automaton based on triangles (compare A161644).
 * @author Gregory Morse
 */
public class A250300 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A250300() {
    super(0, new MonotoneLatticeGrowth(Lattices.HONEYCOMB, 1, 1, Lattices.HONEYCOMB.origin(), Lattices.HONEYCOMB.toPoint(2, 0), Lattices.HONEYCOMB.toPoint(1, -1)), true, null);
  }
}
