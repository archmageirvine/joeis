package irvine.oeis.a364;

import irvine.oeis.StripTilingSequence;

/**
 * A364640 Number of tilings of a 10 X n rectangle using dominoes and trominoes (of any shape).
 * @author Gregory Morse
 */
public class A364640 extends StripTilingSequence {

  /** Construct the sequence. */
  public A364640() {
    super(10, Tiles.DOMINO_TROMINO);
  }
}
