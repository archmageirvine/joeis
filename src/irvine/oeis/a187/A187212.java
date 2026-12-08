package irvine.oeis.a187;

import irvine.oeis.QToothpickSequence;

/**
 * A187212 Q-toothpick sequence in the first quadrant.
 * @author Gregory Morse
 */
public class A187212 extends QToothpickSequence {

  /** Construct the sequence. */
  public A187212() {
    super(Seed.CORNER, Mode.COUNT);
  }
}
