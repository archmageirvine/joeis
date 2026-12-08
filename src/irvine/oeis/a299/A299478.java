package irvine.oeis.a299;

import irvine.oeis.StraightToothpickSequence;

/**
 * A299478 Toothpick sequence on triangular grid with word "abcbc".
 * @author Gregory Morse
 */
public class A299478 extends StraightToothpickSequence {

  /** Construct the sequence. */
  public A299478() {
    super(Mode.WORD, 0, 1, 2, 1, 2);
  }
}
