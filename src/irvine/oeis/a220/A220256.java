package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220256
 * @author Gregory Morse
 */
public class A220256 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220256() {
    super(3, 3, Directions.VERTICAL, -1);
  }
}
