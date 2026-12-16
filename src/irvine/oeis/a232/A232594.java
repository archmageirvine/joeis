package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232594 Number of (5+1)X(n+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally or antidiagonally, with no adjacent elements equal.
 * @author Gregory Morse
 */
public class A232594 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232594() {
    super(6, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true);
  }
}
