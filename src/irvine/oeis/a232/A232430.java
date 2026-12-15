package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232430
 * @author Gregory Morse
 */
public class A232430 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232430() {
    super(7, 2, Directions.VERTICAL, false);
  }
}
