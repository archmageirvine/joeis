package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232673
 * @author Gregory Morse
 */
public class A232673 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232673() {
    super(5, 2, Directions.KING, false);
  }
}
