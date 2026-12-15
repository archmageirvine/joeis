package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232390
 * @author Gregory Morse
 */
public class A232390 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232390() {
    super(8, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
