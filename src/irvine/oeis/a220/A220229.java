package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220229
 * @author Gregory Morse
 */
public class A220229 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220229() {
    super(4, 2, Directions.VERTICAL_BOTH_DIAGONALS, -1);
  }
}
