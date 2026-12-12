package irvine.oeis.a364;

import irvine.oeis.StripTilingSequence;

/**
 * A364617 Number of tilings of a 7 X n rectangle using dominoes and trominoes (of any shape).
 * @author Gregory Morse
 */
public class A364617 extends StripTilingSequence {

  /** Construct the sequence. */
  public A364617() {
    super(7, Tiles.DOMINO_TROMINO);
  }
}
