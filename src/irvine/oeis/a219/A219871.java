package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219871 Number of tilings of an 8 X n rectangle using dominoes and straight (3 X 1) trominoes.
 * @author Gregory Morse
 */
public class A219871 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219871() {
    super(8, Tiles.DOMINO_STRAIGHT);
  }
}
