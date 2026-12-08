package irvine.oeis.a188;

import irvine.oeis.QToothpickSequence;

/**
 * A188346 Number of hearts present in the n-th generation of the Q-toothpick sequence A187210.
 * @author Gregory Morse
 */
public class A188346 extends QToothpickSequence {

  /** Construct the sequence. */
  public A188346() {
    super(Seed.SINGLE, Mode.HEARTS);
  }
}
