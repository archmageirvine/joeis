package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232404 Number of (n+1)X(6+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally or vertically, with no adjacent elements equal.
 * @author Gregory Morse
 */
public class A232404 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232404() {
    super(7, 2, Directions.VERTICAL, true);
  }
}
