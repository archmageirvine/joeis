package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217968 Number of 5Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..2 5Xn array.
 * @author Gregory Morse
 */
public class A217968 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217968() {
    super(5, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
