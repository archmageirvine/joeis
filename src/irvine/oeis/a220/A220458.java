package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220458
 * @author Gregory Morse
 */
public class A220458 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220458() {
    super(4, 2, Directions.VERTICAL_ANTIDIAGONAL, 1);
  }
}
