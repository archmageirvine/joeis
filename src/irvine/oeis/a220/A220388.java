package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220388
 * @author Gregory Morse
 */
public class A220388 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220388() {
    super(3, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, -1);
  }
}
