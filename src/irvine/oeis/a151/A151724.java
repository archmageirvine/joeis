package irvine.oeis.a151;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A151724 First differences of A151723.
 * @author Gregory Morse
 */
public class A151724 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A151724() {
    super(0, new MonotoneLatticeGrowth(Lattices.HEXAGONAL, 1, 1, Lattices.HEXAGONAL.origin()), false, null);
  }
}
