package irvine.oeis.a220;

import irvine.oeis.StripTilingSequence;

/**
 * A220059 Number of tilings of a 9 X n rectangle using right trominoes and 1 X 1 tiles.
 * @author Gregory Morse
 */
public class A220059 extends StripTilingSequence {

  /** Construct the sequence. */
  public A220059() {
    super(9, Tiles.MONOMINO_RIGHT);
  }
}
