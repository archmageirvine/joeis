package irvine.oeis.a220;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A220514 D-toothpick sequence of the third kind starting with a X-shaped cross formed by 4 D-toothpicks.
 * @author Gregory Morse
 */
public class A220514 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A220514() {
    super(Seed.DIAGONAL_CROSS, true, Measure.TOOTHPICKS);
  }
}
