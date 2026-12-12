package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220126 Number of tilings of a 9 X n rectangle using integer-sided rectangular tiles of area 9.
 * @author Gregory Morse
 */
public class A220126 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220126() {
    super(9, Mode.FIXED_AREA, 9);
  }
}
