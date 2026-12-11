package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219972 Number of tilings of an 8 X n rectangle using straight (3 X 1) trominoes and 2 X 2 tiles.
 * @author Gregory Morse
 */
public class A219972 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219972() {
    super(8, Tiles.SQUARE_STRAIGHT);
  }
}
