package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219992 Number of tilings of a 9 X n rectangle using dominoes and right trominoes.
 * @author Gregory Morse
 */
public class A219992 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219992() {
    super(9, Tiles.DOMINO_RIGHT);
  }
}
