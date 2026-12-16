package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232386 Number of (n+1)X(3+1) 0..3 arrays with every element next to itself plus and minus one within the range 0..3 horizontally, vertically or antidiagonally, with no adjacent elements equal.
 * @author Gregory Morse
 */
public class A232386 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232386() {
    super(4, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
