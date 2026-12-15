package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220974
 * @author Gregory Morse
 */
public class A220974 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220974() {
    super(5, 2, Directions.KING, 1);
  }
}
