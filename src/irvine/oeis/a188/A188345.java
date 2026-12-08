package irvine.oeis.a188;

import irvine.oeis.QToothpickSequence;

/**
 * A188345 Number of diamonds present in the n-th generation of the Q-toothpick sequence A187210.
 * @author Gregory Morse
 */
public class A188345 extends QToothpickSequence {

  /** Construct the sequence. */
  public A188345() {
    super(Seed.SINGLE, Mode.DIAMONDS);
  }
}
