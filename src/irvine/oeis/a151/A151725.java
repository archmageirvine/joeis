package irvine.oeis.a151;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A151725 Number of ON states after n generations of cellular automaton rule described by the rulestring B1/S012345678.
 * B1/S012345678.
 * @author Gregory Morse
 */
public class A151725 extends MonotoneLatticeGrowthSequence {

  /** Construct the sequence. */
  public A151725() {
    super(0, new MonotoneLatticeGrowth(Lattices.Z2Q, 1, 1, Lattices.Z2Q.origin()), true, null);
  }
}
