package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232838
 * @author Gregory Morse
 */
public class A232838 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232838() {
    super(7, 2, Directions.DIAGONAL_ANTIDIAGONAL, false);
  }
}
