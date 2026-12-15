package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232675
 * @author Gregory Morse
 */
public class A232675 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232675() {
    super(7, 2, Directions.KING, false);
  }
}
