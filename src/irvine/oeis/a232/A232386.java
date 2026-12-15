package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232386
 * @author Gregory Morse
 */
public class A232386 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232386() {
    super(4, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
