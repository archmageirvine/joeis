package irvine.oeis.a194;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A194278 Total number of polygons after n-th stage in the D-toothpick structure of A194270.
 * @author Gregory Morse
 */
public class A194278 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A194278() {
    super(Seed.DIAGONAL, false, Measure.POLYGONS);
  }
}
