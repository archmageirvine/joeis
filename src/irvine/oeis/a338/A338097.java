package irvine.oeis.a338;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A338097 Number of ON cells after n generations of cellular automaton based on a hexagonal grid and starting with two adjacent ON cells where an OFF cell is turned ON if exactly two of its six neighbors are ON.
 * two adjacent ON cells where an OFF cell is turned ON if exactly two of its six neighbors are ON.
 * @author Gregory Morse
 */
public class A338097 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A338097() {
    super(0, new MonotoneLatticeGrowth(Lattices.HEXAGONAL, 2, 2, Lattices.HEXAGONAL.origin(), Lattices.HEXAGONAL.toPoint(2, 0)), true, null);
  }
}
