package irvine.oeis.a187;

import irvine.oeis.QToothpickSequence;

/**
 * A187216 Q-toothpick sequence starting with two opposite Q-toothpicks centered at the same grid point.
 * @author Gregory Morse
 */
public class A187216 extends QToothpickSequence {

  /** Construct the sequence. */
  public A187216() {
    super(Seed.OPPOSITE, Mode.COUNT);
  }
}
