package irvine.oeis.a194;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A194270 D-toothpick sequence of the second kind (see Comments lines for definition).
 * @author Gregory Morse
 */
public class A194270 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A194270() {
    super(Seed.DIAGONAL, false, Measure.TOOTHPICKS);
  }
}
