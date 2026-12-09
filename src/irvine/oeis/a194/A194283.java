package irvine.oeis.a194;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A194283 Numbers n such that at stage n of A194270 appears for first time a new distinct polygonal shape in the structure.
 * structure.
 * @author Gregory Morse
 */
public class A194283 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A194283() {
    super(Seed.DIAGONAL, false, Measure.DISCOVERIES);
  }
}
