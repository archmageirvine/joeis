package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220965
 * @author Gregory Morse
 */
public class A220965 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220965() {
    super(3, 3, Directions.KING, 1);
  }
}
