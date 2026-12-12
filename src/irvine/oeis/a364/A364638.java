package irvine.oeis.a364;

import irvine.oeis.StripTilingSequence;

/**
 * A364638 Number of tilings of a 9 X n rectangle using dominoes and trominoes (of any shape).
 * @author Gregory Morse
 */
public class A364638 extends StripTilingSequence {

  /** Construct the sequence. */
  public A364638() {
    super(9, Tiles.DOMINO_TROMINO);
  }
}
