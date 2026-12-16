package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220366 Majority value maps: number of nX3 binary arrays indicating the locations of corresponding elements equal to at least half of their horizontal, vertical and antidiagonal neighbors in a random 0..2 nX3 array.
 * @author Gregory Morse
 */
public class A220366 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220366() {
    super(3, 3, Directions.VERTICAL_ANTIDIAGONAL, -1);
  }
}
