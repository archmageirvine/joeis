package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232405
 * @author Gregory Morse
 */
public class A232405 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232405() {
    super(8, 2, Directions.VERTICAL, true);
  }
}
