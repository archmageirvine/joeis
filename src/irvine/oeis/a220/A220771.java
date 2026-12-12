package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220771 Number of tilings of a 5 X n rectangle using integer-sided rectangular tiles of equal area.
 * @author Gregory Morse
 */
public class A220771 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220771() {
    super(5, Mode.EQUAL_AREA, 0);
  }
}
