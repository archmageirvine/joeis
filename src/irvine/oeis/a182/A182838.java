package irvine.oeis.a182;

import irvine.oeis.BranchingToothpickSequence;

/**
 * A182838 H-toothpick sequence in the first quadrant starting with a D-toothpick placed on the diagonal [(0,1), (1,2)] (see Comments for precise definition).
 * (1,2)] (see Comments for precise definition).
 * @author Gregory Morse
 */
public class A182838 extends BranchingToothpickSequence {

  /** Construct the sequence. */
  public A182838() {
    super(Seed.HONEYCOMB_CORNER, false, Measure.TOOTHPICKS);
  }
}
