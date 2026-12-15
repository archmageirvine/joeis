package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232843
 * @author Gregory Morse
 */
public class A232843 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232843() {
    super(5, 2, Directions.VERTICAL_BOTH_DIAGONALS, false);
  }
}
