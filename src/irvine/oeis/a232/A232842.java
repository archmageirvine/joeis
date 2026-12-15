package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232842
 * @author Gregory Morse
 */
public class A232842 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232842() {
    super(4, 2, Directions.VERTICAL_BOTH_DIAGONALS, false);
  }
}
