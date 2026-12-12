package irvine.oeis.a322;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A322502 Number of tilings of a 9 X n rectangle using V (2m+1)-ominoes (m &gt;= 0) in standard orientation.
 * @author Gregory Morse
 */
public class A322502 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A322502() {
    super(9, Mode.STANDARD_V, 0);
  }
}
