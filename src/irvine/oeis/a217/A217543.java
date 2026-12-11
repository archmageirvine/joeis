package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217543 Number of n X 4 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random 0..2 n X 4 array.
 * @author Gregory Morse
 */
public class A217543 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217543() {
    super(4, 3, Directions.KING);
  }
}
