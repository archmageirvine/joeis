package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232911 Number of (3+1)X(n+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally or antidiagonally.
 * @author Gregory Morse
 */
public class A232911 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232911() {
    super(4, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false);
  }
}
