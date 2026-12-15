package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220066
 * @author Gregory Morse
 */
public class A220066 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220066() {
    super(3, 2, Directions.VERTICAL, -1);
  }
}
