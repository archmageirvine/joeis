package irvine.oeis.a322;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A322499 Number of tilings of a 6 X n rectangle using V (2m+1)-ominoes (m &gt;= 0) in standard orientation.
 * @author Gregory Morse
 */
public class A322499 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A322499() {
    super(6, Mode.STANDARD_V, 0);
  }
}
