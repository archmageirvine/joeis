package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220770 Number of tilings of a 4 X n rectangle using integer-sided rectangular tiles of equal area.
 * @author Gregory Morse
 */
public class A220770 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220770() {
    super(4, Mode.EQUAL_AREA, 0);
  }
}
