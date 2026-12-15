package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232844
 * @author Gregory Morse
 */
public class A232844 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232844() {
    super(6, 2, Directions.VERTICAL_BOTH_DIAGONALS, false);
  }
}
