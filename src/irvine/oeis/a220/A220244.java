package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220244
 * @author Gregory Morse
 */
public class A220244 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220244() {
    super(3, 2, Directions.KING, 2);
  }
}
