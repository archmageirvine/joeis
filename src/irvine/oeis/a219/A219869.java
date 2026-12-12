package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219869 Number of tilings of a 6 X n rectangle using dominoes and straight (3 X 1) trominoes.
 * @author Gregory Morse
 */
public class A219869 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219869() {
    super(6, Tiles.DOMINO_STRAIGHT);
  }
}
