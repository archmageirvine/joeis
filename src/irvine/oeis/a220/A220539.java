package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220539
 * @author Gregory Morse
 */
public class A220539 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220539() {
    super(3, 2, Directions.VERTICAL_BOTH_DIAGONALS, 1);
  }
}
