package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232576 Number of (n+1)X(5+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally, vertically or antidiagonally.
 * @author Gregory Morse
 */
public class A232576 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232576() {
    super(6, 2, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
