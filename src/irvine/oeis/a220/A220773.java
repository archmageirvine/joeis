package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220773 Number of tilings of a 7 X n rectangle using integer-sided rectangular tiles of equal area.
 * @author Gregory Morse
 */
public class A220773 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220773() {
    super(7, Mode.EQUAL_AREA, 0);
  }
}
