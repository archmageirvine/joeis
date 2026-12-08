package irvine.oeis.a139;

import irvine.oeis.StraightToothpickSequence;

/**
 * A139252 Number of segments needed to draw the toothpick structure of A139250 as it is after n stages.
 * @author Gregory Morse
 */
public class A139252 extends StraightToothpickSequence {

  /** Construct the sequence. */
  public A139252() {
    super(Mode.SEGMENTS, 0, 1);
  }
}
