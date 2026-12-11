package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219870 Number of tilings of a 7 X n rectangle using dominoes and straight (3 X 1) trominoes.
 * @author Gregory Morse
 */
public class A219870 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219870() {
    super(7, Tiles.DOMINO_STRAIGHT);
  }
}
