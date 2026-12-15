package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220973
 * @author Gregory Morse
 */
public class A220973 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220973() {
    super(4, 2, Directions.KING, 1);
  }
}
