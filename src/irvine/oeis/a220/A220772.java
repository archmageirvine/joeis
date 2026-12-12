package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220772 Number of tilings of a 6 X n rectangle using integer-sided rectangular tiles of equal area.
 * @author Gregory Morse
 */
public class A220772 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220772() {
    super(6, Mode.EQUAL_AREA, 0);
  }
}
