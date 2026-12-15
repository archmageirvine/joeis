package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220326
 * @author Gregory Morse
 */
public class A220326 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220326() {
    super(5, 2, Directions.HORIZONTAL_ANTIDIAGONAL, 2);
  }
}
