package irvine.oeis.a322;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A322500 Number of tilings of a 7 X n rectangle using V (2m+1)-ominoes (m &gt;= 0) in standard orientation.
 * @author Gregory Morse
 */
public class A322500 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A322500() {
    super(7, Mode.STANDARD_V, 0);
  }
}
