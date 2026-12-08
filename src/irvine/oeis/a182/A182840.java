package irvine.oeis.a182;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A182840 Toothpick sequence on hexagonal net.
 * @author Gregory Morse
 */
public class A182840 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A182840() {
    super(Seed.HEXAGONAL, false, Measure.TOOTHPICKS);
  }
}
