package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220329
 * @author Gregory Morse
 */
public class A220329 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220329() {
    super(2, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 2);
  }
}
