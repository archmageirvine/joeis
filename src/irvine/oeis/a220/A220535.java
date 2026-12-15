package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220535
 * @author Gregory Morse
 */
public class A220535 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220535() {
    super(4, 2, Directions.DIAGONAL_ANTIDIAGONAL, 1);
  }
}
