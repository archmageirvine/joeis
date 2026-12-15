package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232428
 * @author Gregory Morse
 */
public class A232428 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232428() {
    super(5, 2, Directions.VERTICAL, false);
  }
}
