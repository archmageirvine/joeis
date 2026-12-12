package irvine.oeis.a219;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A219928 Number of tilings of a 9 X n rectangle using integer-sided square tiles.
 * @author Gregory Morse
 */
public class A219928 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A219928() {
    super(9, Mode.SQUARES, 1);
  }
}
