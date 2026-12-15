package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232514
 * @author Gregory Morse
 */
public class A232514 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232514() {
    super(8, 2, Directions.DIAGONAL_ANTIDIAGONAL, true);
  }
}
