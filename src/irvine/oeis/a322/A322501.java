package irvine.oeis.a322;

import irvine.oeis.RectangularTileStripSequence;

/**
 * A322501 Number of tilings of an 8 X n rectangle using V (2m+1)-ominoes (m &gt;= 0) in standard orientation.
 * @author Gregory Morse
 */
public class A322501 extends RectangularTileStripSequence {

  /** Construct the sequence. */
  public A322501() {
    super(8, Mode.STANDARD_V, 0);
  }
}
