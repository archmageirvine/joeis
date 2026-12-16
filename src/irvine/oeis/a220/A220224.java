package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220224 Majority value maps: number of n X 4 binary arrays indicating the locations of corresponding elements equal to at least half of their horizontal, diagonal and antidiagonal neighbors in a random 0..1 n X 4 array.
 * @author Gregory Morse
 */
public class A220224 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220224() {
    super(4, 2, Directions.DIAGONAL_ANTIDIAGONAL, -1);
  }
}
