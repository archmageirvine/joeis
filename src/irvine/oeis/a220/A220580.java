package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220580
 * @author Gregory Morse
 */
public class A220580 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220580() {
    super(2, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 1);
  }
}
