package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220366
 * @author Gregory Morse
 */
public class A220366 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220366() {
    super(3, 3, Directions.VERTICAL_ANTIDIAGONAL, -1);
  }
}
