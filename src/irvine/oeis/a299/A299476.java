package irvine.oeis.a299;

import irvine.oeis.StraightToothpickSequence;

/**
 * A299476 Toothpick sequence on triangular grid with word "abcb".
 * @author Gregory Morse
 */
public class A299476 extends StraightToothpickSequence {

  /** Construct the sequence. */
  public A299476() {
    super(Mode.WORD, 0, 1, 2, 1);
  }
}
