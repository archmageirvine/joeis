package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232843 Number of (4+1)X(n+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally, diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A232843 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232843() {
    super(5, 2, Directions.VERTICAL_BOTH_DIAGONALS, false);
  }
}
