package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219970 Number of tilings of a 6 X n rectangle using straight (3 X 1) trominoes and 2 X 2 tiles.
 * @author Gregory Morse
 */
public class A219970 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219970() {
    super(6, Tiles.SQUARE_STRAIGHT);
  }
}
