package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217546 Number of nX7 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random 0..2 nX7 array.
 * @author Gregory Morse
 */
public class A217546 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217546() {
    super(7, 3, Directions.KING);
  }
}
