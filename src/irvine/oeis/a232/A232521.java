package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232521
 * @author Gregory Morse
 */
public class A232521 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232521() {
    super(7, 2, Directions.VERTICAL_BOTH_DIAGONALS, true);
  }
}
