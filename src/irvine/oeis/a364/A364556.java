package irvine.oeis.a364;

import irvine.oeis.StripTilingSequence;

/**
 * A364556 Number of tilings of a 5 X n rectangle using dominoes and trominoes (of any shape).
 * @author Gregory Morse
 */
public class A364556 extends StripTilingSequence {

  /** Construct the sequence. */
  public A364556() {
    super(5, Tiles.DOMINO_TROMINO);
  }
}
