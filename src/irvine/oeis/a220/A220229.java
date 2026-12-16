package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220229 Majority value maps: number of 4Xn binary arrays indicating the locations of corresponding elements equal to at least half of their horizontal, diagonal and antidiagonal neighbors in a random 0..1 4Xn array.
 * @author Gregory Morse
 */
public class A220229 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220229() {
    super(4, 2, Directions.VERTICAL_BOTH_DIAGONALS, -1);
  }
}
