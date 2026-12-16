package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220389 Majority value maps: number of 4 X n binary arrays indicating the locations of corresponding elements equal to at least half of their horizontal and antidiagonal neighbors in a random 0..1 4 X n array.
 * @author Gregory Morse
 */
public class A220389 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220389() {
    super(4, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, -1);
  }
}
