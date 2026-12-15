package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220214
 * @author Gregory Morse
 */
public class A220214 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220214() {
    super(3, 2, Directions.KING, -1);
  }
}
