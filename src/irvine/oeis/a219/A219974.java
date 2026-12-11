package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219974 Number of tilings of a 10 X n rectangle using straight (3 X 1) trominoes and 2 X 2 tiles.
 * @author Gregory Morse
 */
public class A219974 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219974() {
    super(10, Tiles.SQUARE_STRAIGHT);
  }
}
