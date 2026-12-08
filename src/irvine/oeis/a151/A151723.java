package irvine.oeis.a151;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A151723 Total number of ON states after n generations of cellular automaton based on hexagons.
 * @author Gregory Morse
 */
public class A151723 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A151723() {
    super(0, new MonotoneLatticeGrowth(Lattices.HEXAGONAL, 1, 1, Lattices.HEXAGONAL.origin()), true, null);
  }
}
