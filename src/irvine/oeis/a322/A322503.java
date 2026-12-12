package irvine.oeis.a322;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A322503 Number of tilings of a 10 X n rectangle using V (2m+1)-ominoes (m &gt;= 0) in standard orientation.
 * @author Gregory Morse
 */
public class A322503 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A322503() {
    super(10, Mode.STANDARD_V, 0);
  }
}
