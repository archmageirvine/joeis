package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220305 Majority value maps: number of nX3 binary arrays indicating the locations of corresponding elements equal to at least half of their horizontal, vertical and antidiagonal neighbors in a random 0..1 nX3 array.
 * @author Gregory Morse
 */
public class A220305 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220305() {
    super(3, 2, Directions.VERTICAL_ANTIDIAGONAL, -1);
  }
}
