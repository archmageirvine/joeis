package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220924
 * @author Gregory Morse
 */
public class A220924 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220924() {
    super(3, 3, Directions.VERTICAL_BOTH_DIAGONALS, -1);
  }
}
