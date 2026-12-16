package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232837 Number of (n+1)X(5+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally, diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A232837 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232837() {
    super(6, 2, Directions.DIAGONAL_ANTIDIAGONAL, false);
  }
}
