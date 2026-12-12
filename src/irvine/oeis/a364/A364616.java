package irvine.oeis.a364;

import irvine.oeis.StripTilingSequence;

/**
 * A364616 Number of tilings of a 6 X n rectangle using dominoes and trominoes (of any shape).
 * @author Gregory Morse
 */
public class A364616 extends StripTilingSequence {

  /** Construct the sequence. */
  public A364616() {
    super(6, Tiles.DOMINO_TROMINO);
  }
}
