package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220457
 * @author Gregory Morse
 */
public class A220457 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220457() {
    super(3, 2, Directions.VERTICAL_ANTIDIAGONAL, 1);
  }
}
