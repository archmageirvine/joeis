package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232387 Number of (n+1)X(4+1) 0..3 arrays with every element next to itself plus and minus one within the range 0..3 horizontally, vertically or antidiagonally, with no adjacent elements equal.
 * @author Gregory Morse
 */
public class A232387 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232387() {
    super(5, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
