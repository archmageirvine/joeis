package irvine.oeis.a220;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A220500 D-toothpick sequence of the third kind starting with a single toothpick.
 * @author Gregory Morse
 */
public class A220500 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A220500() {
    super(Seed.VERTICAL, true, Measure.TOOTHPICKS);
  }
}
