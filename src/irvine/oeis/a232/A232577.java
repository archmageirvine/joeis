package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232577 Number of (n+1)X(6+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally, vertically or antidiagonally.
 * @author Gregory Morse
 */
public class A232577 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232577() {
    super(7, 2, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
