package irvine.oeis.a219;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A219929 Number of tilings of a 10 X n rectangle using integer-sided square tiles.
 * @author Gregory Morse
 */
public class A219929 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A219929() {
    super(10, Mode.SQUARES, 1);
  }
}
