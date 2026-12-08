package irvine.oeis.a170;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.oeis.ca.MonotoneLatticeGrowthSequence;

/**
 * A170883 "Corner" sequence associated with A161644 and A161645.
 * @author Gregory Morse
 */
public class A170883 extends MonotoneLatticeGrowthSequence {

  private static final Lattice LATTICE = Lattices.HONEYCOMB;

  /** Construct the sequence. */
  public A170883() {
    super(0, new MonotoneLatticeGrowth(LATTICE, 1, 1,
      p -> LATTICE.ordinate(p, 1) >= 0 || LATTICE.ordinate(p, 0) + LATTICE.ordinate(p, 1) > 0,
      LATTICE.origin()), true, null);
  }
}
