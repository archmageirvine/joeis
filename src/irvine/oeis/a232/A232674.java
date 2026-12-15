package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232674
 * @author Gregory Morse
 */
public class A232674 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232674() {
    super(6, 2, Directions.KING, false);
  }
}
