package irvine.oeis.a220;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A220512 D-toothpick sequence of the third kind starting with a cross formed by 4 toothpicks.
 * @author Gregory Morse
 */
public class A220512 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A220512() {
    super(Seed.CROSS, true, Measure.TOOTHPICKS);
  }
}
