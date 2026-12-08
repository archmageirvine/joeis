package irvine.oeis.a194;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A194276 Number of distinct polygonal shapes after n-th stage in the D-toothpick structure of A194270.
 * @author Gregory Morse
 */
public class A194276 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A194276() {
    super(Seed.DIAGONAL, false, Measure.SHAPES);
  }
}
