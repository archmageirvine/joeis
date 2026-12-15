package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220403
 * @author Gregory Morse
 */
public class A220403 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220403() {
    super(3, 2, Directions.DIAGONAL_ANTIDIAGONAL, 2);
  }
}
