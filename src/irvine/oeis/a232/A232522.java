package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232522 Number of (7+1)X(n+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally, diagonally or antidiagonally, with no adjacent elements equal.
 * @author Gregory Morse
 */
public class A232522 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232522() {
    super(8, 2, Directions.VERTICAL_BOTH_DIAGONALS, true);
  }
}
