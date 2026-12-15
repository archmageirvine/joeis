package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220389
 * @author Gregory Morse
 */
public class A220389 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220389() {
    super(4, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, -1);
  }
}
