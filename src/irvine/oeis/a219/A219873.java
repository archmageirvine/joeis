package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219873 Number of tilings of a 10 X n rectangle using dominoes and straight (3 X 1) trominoes.
 * @author Gregory Morse
 */
public class A219873 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219873() {
    super(10, Tiles.DOMINO_STRAIGHT);
  }
}
