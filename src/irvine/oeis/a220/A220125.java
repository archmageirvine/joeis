package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220125 Number of tilings of an 8 X n rectangle using integer-sided rectangular tiles of area 8.
 * @author Gregory Morse
 */
public class A220125 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220125() {
    super(8, Mode.FIXED_AREA, 8);
  }
}
