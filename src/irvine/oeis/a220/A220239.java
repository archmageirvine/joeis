package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220239
 * @author Gregory Morse
 */
public class A220239 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220239() {
    super(3, 2, Directions.VERTICAL, 2);
  }
}
