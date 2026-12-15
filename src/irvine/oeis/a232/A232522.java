package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232522
 * @author Gregory Morse
 */
public class A232522 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232522() {
    super(8, 2, Directions.VERTICAL_BOTH_DIAGONALS, true);
  }
}
