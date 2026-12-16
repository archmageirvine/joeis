package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220066 Majority value maps: number of nX3 binary arrays indicating the locations of corresponding elements equal to at least half of their horizontal and vertical neighbors in a random 0..1 nX3 array.
 * @author Gregory Morse
 */
public class A220066 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220066() {
    super(3, 2, Directions.VERTICAL, -1);
  }
}
