package irvine.oeis.a350;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A350632 a(n) is the total number of ON cells at stage n of a cellular automaton where cells are turned ON when they have one or two neighbors ON (see Comments for precise definition).
 * they have one or two neighbors ON (see Comments for precise definition).
 * @author Gregory Morse
 */
public class A350632 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A350632() {
    super(0, new MonotoneLatticeGrowth(Lattices.Z2Q, 1, 2, Lattices.Z2Q.origin()), true, null);
  }
}
