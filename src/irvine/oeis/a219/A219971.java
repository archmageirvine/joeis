package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219971 Number of tilings of a 7 X n rectangle using straight (3 X 1) trominoes and 2 X 2 tiles.
 * @author Gregory Morse
 */
public class A219971 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219971() {
    super(7, Tiles.SQUARE_STRAIGHT);
  }
}
