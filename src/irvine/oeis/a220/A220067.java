package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220067
 * @author Gregory Morse
 */
public class A220067 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220067() {
    super(4, 2, Directions.VERTICAL, -1);
  }
}
