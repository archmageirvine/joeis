package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219973 Number of tilings of a 9 X n rectangle using straight (3 X 1) trominoes and 2 X 2 tiles.
 * @author Gregory Morse
 */
public class A219973 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219973() {
    super(9, Tiles.SQUARE_STRAIGHT);
  }
}
