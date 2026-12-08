package irvine.oeis.a194;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A194432 D-toothpick sequence starting with a cross formed by 4 toothpicks.
 * @author Gregory Morse
 */
public class A194432 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A194432() {
    super(Seed.CROSS, false, Measure.TOOTHPICKS);
  }
}
