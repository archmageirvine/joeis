package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220937
 * @author Gregory Morse
 */
public class A220937 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220937() {
    super(3, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 2);
  }
}
