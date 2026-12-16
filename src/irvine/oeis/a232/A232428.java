package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232428 Number of (n+1)X(4+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally or vertically.
 * @author Gregory Morse
 */
public class A232428 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232428() {
    super(5, 2, Directions.VERTICAL, false);
  }
}
