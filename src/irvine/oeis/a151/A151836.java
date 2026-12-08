package irvine.oeis.a151;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A151836 First differences of A147552.
 * @author Gregory Morse
 */
public class A151836 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A151836() {
    super(1, new MonotoneLatticeGrowth(Lattices.FCC, 1, 1, Lattices.FCC.origin()), false, p -> Lattices.FCC.ordinate(p, 2) == 0);
  }
}
