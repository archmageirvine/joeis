package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220769 Number of tilings of a 3 X n rectangle using integer-sided rectangular tiles of equal area.
 * @author Gregory Morse
 */
public class A220769 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220769() {
    super(3, Mode.EQUAL_AREA, 0);
  }
}
