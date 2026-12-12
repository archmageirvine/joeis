package irvine.oeis.a270;

import irvine.oeis.StripTilingSequence;

/**
 * A270070 Number of tilings of a 10 X n rectangle using monominoes and trominoes of any shape.
 * @author Gregory Morse
 */
public class A270070 extends StripTilingSequence {

  /** Construct the sequence. */
  public A270070() {
    super(10, Tiles.MONOMINO_TROMINO);
  }
}
