package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220284
 * @author Gregory Morse
 */
public class A220284 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220284() {
    super(3, 2, Directions.VERTICAL, 1);
  }
}
