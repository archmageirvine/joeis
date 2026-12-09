package irvine.oeis.a151;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A151731 Number of ON states after n generations of cellular automaton based on square grid with each cell adjacent to its eight neighbors.
 * adjacent to its eight neighbors.
 * @author Gregory Morse
 */
public class A151731 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A151731() {
    super(0, new MonotoneLatticeGrowth(Lattices.Z2Q, 2, 2, Lattices.Z2Q.origin(), Lattices.Z2Q.toPoint(1, 0)), true, null);
  }
}
