package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232836
 * @author Gregory Morse
 */
public class A232836 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232836() {
    super(5, 2, Directions.DIAGONAL_ANTIDIAGONAL, false);
  }
}
