package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219949 Number of tilings of an 8 X n rectangle using right trominoes and 2 X 2 tiles.
 * @author Gregory Morse
 */
public class A219949 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219949() {
    super(8, Tiles.SQUARE_RIGHT);
  }
}
