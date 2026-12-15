package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232907
 * @author Gregory Morse
 */
public class A232907 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232907() {
    super(8, 2, Directions.HORIZONTAL_ANTIDIAGONAL, false);
  }
}
