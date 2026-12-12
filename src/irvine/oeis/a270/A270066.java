package irvine.oeis.a270;

import irvine.oeis.StripTilingSequence;

/**
 * A270066 Number of tilings of a 6 X n rectangle using monominoes and trominoes of any shape.
 * @author Gregory Morse
 */
public class A270066 extends StripTilingSequence {

  /** Construct the sequence. */
  public A270066() {
    super(6, Tiles.MONOMINO_TROMINO);
  }
}
