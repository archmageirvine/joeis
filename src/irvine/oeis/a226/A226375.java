package irvine.oeis.a226;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A226375 Number of tilings of an 11 X n rectangle using integer-sided square tiles of area &gt; 1.
 * @author Gregory Morse
 */
public class A226375 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A226375() {
    super(11, Mode.SQUARES, 2);
  }
}
