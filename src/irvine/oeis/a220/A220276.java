package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220276
 * @author Gregory Morse
 */
public class A220276 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220276() {
    super(3, 2, Directions.VERTICAL_ANTIDIAGONAL, 2);
  }
}
