package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220224
 * @author Gregory Morse
 */
public class A220224 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220224() {
    super(4, 2, Directions.DIAGONAL_ANTIDIAGONAL, -1);
  }
}
