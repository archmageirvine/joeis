package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220581
 * @author Gregory Morse
 */
public class A220581 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220581() {
    super(3, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 1);
  }
}
