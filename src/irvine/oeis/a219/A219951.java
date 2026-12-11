package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219951 Number of tilings of a 10 X n rectangle using right trominoes and 2 X 2 tiles.
 * @author Gregory Morse
 */
public class A219951 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219951() {
    super(10, Tiles.SQUARE_RIGHT);
  }
}
