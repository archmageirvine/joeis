package irvine.oeis.a194;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A194700 D-toothpick sequence of the third kind (see Comments lines for definition).
 * @author Gregory Morse
 */
public class A194700 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A194700() {
    super(Seed.DIAGONAL, true, Measure.TOOTHPICKS);
  }
}
