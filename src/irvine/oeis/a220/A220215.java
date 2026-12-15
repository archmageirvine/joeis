package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220215
 * @author Gregory Morse
 */
public class A220215 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220215() {
    super(4, 2, Directions.KING, -1);
  }
}
