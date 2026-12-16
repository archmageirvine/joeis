package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220924 Majority value maps: number of 3 X n binary arrays indicating the locations of corresponding elements equal to at least half of their horizontal, diagonal and antidiagonal neighbors in a random 0..2 3 X n array.
 * @author Gregory Morse
 */
public class A220924 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220924() {
    super(3, 3, Directions.VERTICAL_BOTH_DIAGONALS, -1);
  }
}
