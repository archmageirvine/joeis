package irvine.oeis.a364;

import irvine.oeis.StripTilingSequence;

/**
 * A364632 Number of tilings of an 8 X n rectangle using dominoes and trominoes (of any shape).
 * @author Gregory Morse
 */
public class A364632 extends StripTilingSequence {

  /** Construct the sequence. */
  public A364632() {
    super(8, Tiles.DOMINO_TROMINO);
  }
}
