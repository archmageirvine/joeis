package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232911
 * @author Gregory Morse
 */
public class A232911 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232911() {
    super(4, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false);
  }
}
