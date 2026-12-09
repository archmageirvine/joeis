package irvine.oeis.a170;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A170905 Consider the hexagonal cellular automaton defined in A151723, A151724; a(n) = number of cells that go from OFF to ON at stage n, if we only look at a 60-degree wedge (including the two bounding edges).
 * from OFF to ON at stage n, if we only look at a 60-degree wedge (including the two bounding edges).
 * @author Gregory Morse
 */
public class A170905 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A170905() {
    super(0, new MonotoneLatticeGrowth(Lattices.HEXAGONAL, 1, 1, Lattices.HEXAGONAL.origin()), false,
      p -> Lattices.HEXAGONAL.ordinate(p, 1) >= 0 && Lattices.HEXAGONAL.ordinate(p, 0) >= Lattices.HEXAGONAL.ordinate(p, 1));
  }
}
