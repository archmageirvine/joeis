package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232912
 * @author Gregory Morse
 */
public class A232912 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232912() {
    super(5, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false);
  }
}
