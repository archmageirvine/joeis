package irvine.oeis.a188;

import irvine.oeis.QToothpickSequence;

/**
 * A188344 Number of circles present in the n-th generation of the Q-toothpick sequence A187210.
 * @author Gregory Morse
 */
public class A188344 extends QToothpickSequence {

  /** Construct the sequence. */
  public A188344() {
    super(Seed.SINGLE, Mode.CIRCLES);
  }
}
