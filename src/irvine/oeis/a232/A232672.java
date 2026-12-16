package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232672 Number of (n+1)X(3+1) 0..2 arrays with every element next to itself plus and minus one within the range 0..2 horizontally, vertically, diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A232672 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232672() {
    super(4, 2, Directions.KING, false);
  }
}
