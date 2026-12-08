package irvine.oeis.a194;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A194434 D-toothpick sequence of the second kind starting with a X-shaped cross formed by 4 D-toothpicks.
 * @author Gregory Morse
 */
public class A194434 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A194434() {
    super(Seed.DIAGONAL_CROSS, false, Measure.TOOTHPICKS);
  }
}
