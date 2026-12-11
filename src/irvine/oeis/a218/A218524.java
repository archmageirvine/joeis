package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218524 Number of 3Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..3 3Xn array.
 * @author Gregory Morse
 */
public class A218524 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218524() {
    super(3, 4, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
