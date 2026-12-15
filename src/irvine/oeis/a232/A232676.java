package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232676
 * @author Gregory Morse
 */
public class A232676 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232676() {
    super(8, 2, Directions.KING, false);
  }
}
