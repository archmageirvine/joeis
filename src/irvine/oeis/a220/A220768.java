package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220768 Number of tilings of a 2 X n rectangle using integer-sided rectangular tiles of equal area.
 * @author Gregory Morse
 */
public class A220768 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220768() {
    super(2, Mode.EQUAL_AREA, 0);
  }
}
