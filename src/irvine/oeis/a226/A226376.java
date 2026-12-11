package irvine.oeis.a226;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A226376 Number of tilings of a 12 X n rectangle using integer-sided square tiles of area &gt; 1.
 * @author Gregory Morse
 */
public class A226376 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A226376() {
    super(12, Mode.SQUARES, 2);
  }
}
