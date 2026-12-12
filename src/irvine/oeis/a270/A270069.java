package irvine.oeis.a270;

import irvine.oeis.StripTilingSequence;

/**
 * A270069 Number of tilings of a 9 X n rectangle using monominoes and trominoes of any shape.
 * @author Gregory Morse
 */
public class A270069 extends StripTilingSequence {

  /** Construct the sequence. */
  public A270069() {
    super(9, Tiles.MONOMINO_TROMINO);
  }
}
