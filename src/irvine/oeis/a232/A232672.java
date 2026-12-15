package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232672
 * @author Gregory Morse
 */
public class A232672 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232672() {
    super(4, 2, Directions.KING, false);
  }
}
