package irvine.oeis.a220;

import irvine.oeis.StripTilingSequence;

/**
 * A220058 Number of tilings of an 8 X n rectangle using right trominoes and 1 X 1 tiles.
 * @author Gregory Morse
 */
public class A220058 extends StripTilingSequence {

  /** Construct the sequence. */
  public A220058() {
    super(8, Tiles.MONOMINO_RIGHT);
  }
}
