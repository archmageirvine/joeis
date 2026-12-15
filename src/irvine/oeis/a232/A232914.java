package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232914
 * @author Gregory Morse
 */
public class A232914 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232914() {
    super(7, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false);
  }
}
