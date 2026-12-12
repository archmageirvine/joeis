package irvine.oeis.a270;

import irvine.oeis.StripTilingSequence;

/**
 * A270067 Number of tilings of a 7 X n rectangle using monominoes and trominoes of any shape.
 * @author Gregory Morse
 */
public class A270067 extends StripTilingSequence {

  /** Construct the sequence. */
  public A270067() {
    super(7, Tiles.MONOMINO_TROMINO);
  }
}
