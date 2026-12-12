package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217962 Number of nX6 arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..2 nX6 array.
 * @author Gregory Morse
 */
public class A217962 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217962() {
    super(6, 3, Directions.HORIZONTAL_ANTIDIAGONAL);
  }
}
