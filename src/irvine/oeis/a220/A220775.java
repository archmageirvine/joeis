package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220775 Number of tilings of a 9 X n rectangle using integer-sided rectangular tiles of equal area.
 * @author Gregory Morse
 */
public class A220775 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220775() {
    super(9, Mode.EQUAL_AREA, 0);
  }
}
