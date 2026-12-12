package irvine.oeis.a220;

import irvine.oeis.StripTilingSequence;

/**
 * A220060 Number of tilings of a 10 X n rectangle using right trominoes and 1 X 1 tiles.
 * @author Gregory Morse
 */
public class A220060 extends StripTilingSequence {

  /** Construct the sequence. */
  public A220060() {
    super(10, Tiles.MONOMINO_RIGHT);
  }
}
