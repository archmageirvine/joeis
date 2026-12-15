package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220275
 * @author Gregory Morse
 */
public class A220275 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220275() {
    super(2, 2, Directions.VERTICAL_ANTIDIAGONAL, 2);
  }
}
