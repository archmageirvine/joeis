package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218067 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..1 4Xn array.
 * @author Gregory Morse
 */
public class A218067 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218067() {
    super(4, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
