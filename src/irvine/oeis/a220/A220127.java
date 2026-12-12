package irvine.oeis.a220;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A220127 Number of tilings of a 10 X n rectangle using integer-sided rectangular tiles of area 10.
 * @author Gregory Morse
 */
public class A220127 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A220127() {
    super(10, Mode.FIXED_AREA, 10);
  }
}
