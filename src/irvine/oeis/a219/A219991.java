package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219991 Number of tilings of an 8 X n rectangle using dominoes and right trominoes.
 * @author Gregory Morse
 */
public class A219991 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219991() {
    super(8, Tiles.DOMINO_RIGHT);
  }
}
