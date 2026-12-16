package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232514 Number of (n+1)X(7+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally, diagonally or antidiagonally, with no adjacent elements equal.
 * @author Gregory Morse
 */
public class A232514 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232514() {
    super(8, 2, Directions.DIAGONAL_ANTIDIAGONAL, true);
  }
}
