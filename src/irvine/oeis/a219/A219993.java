package irvine.oeis.a219;

import irvine.oeis.StripTilingSequence;

/**
 * A219993 Number of tilings of a 10 X n rectangle using dominoes and right trominoes.
 * @author Gregory Morse
 */
public class A219993 extends StripTilingSequence {

  /** Construct the sequence. */
  public A219993() {
    super(10, Tiles.DOMINO_RIGHT);
  }
}
