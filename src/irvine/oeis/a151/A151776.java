package irvine.oeis.a151;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A151776 Number of ON states after n generations of cellular automaton based on f.c.c. lattice with each cell adjacent to its twelve neighbors.
 * adjacent to its twelve neighbors.
 * @author Gregory Morse
 */
public class A151776 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A151776() {
    super(0, new MonotoneLatticeGrowth(Lattices.FCC, 1, 1, Lattices.FCC.origin()), true, null);
  }
}
