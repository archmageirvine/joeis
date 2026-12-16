package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220067 Majority value maps: number of nX4 binary arrays indicating the locations of corresponding elements equal to at least half of their horizontal and vertical neighbors in a random 0..1 nX4 array.
 * @author Gregory Morse
 */
public class A220067 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220067() {
    super(4, 2, Directions.VERTICAL, -1);
  }
}
