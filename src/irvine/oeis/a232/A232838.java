package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232838 Number of (n+1)X(6+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally, diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A232838 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232838() {
    super(7, 2, Directions.DIAGONAL_ANTIDIAGONAL, false);
  }
}
