package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219868 Number of tilings of a 5 X n rectangle using dominoes and straight (3 X 1) trominoes.
 * @author Gregory Morse
 */
public class A219868 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219868() {
    super(5, Tiles.DOMINO_STRAIGHT);
  }
}
