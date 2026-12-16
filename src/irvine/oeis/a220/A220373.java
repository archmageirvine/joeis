package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220373 Equals two maps: number of nX3 binary arrays indicating the locations of corresponding elements equal to exactly two of their horizontal and vertical neighbors in a random 0..2 nX3 array.
 * @author Gregory Morse
 */
public class A220373 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220373() {
    super(3, 3, Directions.VERTICAL, 2);
  }
}
