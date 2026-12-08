package irvine.oeis.a212;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A212008 D-toothpick sequence of the second kind starting with a single toothpick.
 * @author Gregory Morse
 */
public class A212008 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A212008() {
    super(Seed.VERTICAL, false, Measure.TOOTHPICKS);
  }
}
