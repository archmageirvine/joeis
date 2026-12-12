package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219950 Number of tilings of a 9 X n rectangle using right trominoes and 2 X 2 tiles.
 * @author Gregory Morse
 */
public class A219950 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219950() {
    super(9, Tiles.SQUARE_RIGHT);
  }
}
