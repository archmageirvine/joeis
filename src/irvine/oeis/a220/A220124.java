package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220124 Number of tilings of a 6 X n rectangle using integer-sided rectangular tiles of area 6.
 * @author Gregory Morse
 */
public class A220124 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220124() {
    super(6, Mode.FIXED_AREA, 6);
  }
}
