package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232521 Number of (6+1)X(n+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally, diagonally or antidiagonally, with no adjacent elements equal.
 * @author Gregory Morse
 */
public class A232521 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232521() {
    super(7, 2, Directions.VERTICAL_BOTH_DIAGONALS, true);
  }
}
