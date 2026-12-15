package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220330
 * @author Gregory Morse
 */
public class A220330 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220330() {
    super(3, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 2);
  }
}
