package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220383
 * @author Gregory Morse
 */
public class A220383 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220383() {
    super(5, 2, Directions.HORIZONTAL_ANTIDIAGONAL, -1);
  }
}
