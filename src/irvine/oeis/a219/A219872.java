package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219872 Number of tilings of a 9 X n rectangle using dominoes and straight (3 X 1) trominoes.
 * @author Gregory Morse
 */
public class A219872 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219872() {
    super(9, Tiles.DOMINO_STRAIGHT);
  }
}
