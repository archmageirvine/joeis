package irvine.oeis.a270;

import irvine.oeis.StripTilingSequence;

/**
 * A270068 Number of tilings of an 8 X n rectangle using monominoes and trominoes of any shape.
 * @author Gregory Morse
 */
public class A270068 extends StripTilingSequence {

  /** Construct the sequence. */
  public A270068() {
    super(8, Tiles.MONOMINO_TROMINO);
  }
}
