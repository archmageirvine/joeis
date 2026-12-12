package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218070 Number of 7Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..1 7Xn array.
 * @author Gregory Morse
 */
public class A218070 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218070() {
    super(7, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
