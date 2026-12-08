package irvine.oeis.a187;

import irvine.oeis.QToothpickSequence;

/**
 * A187210 Q-toothpick sequence (see Comments for precise definition).
 * @author Gregory Morse
 */
public class A187210 extends QToothpickSequence {

  /** Construct the sequence. */
  public A187210() {
    super(Seed.SINGLE, Mode.COUNT);
  }
}
